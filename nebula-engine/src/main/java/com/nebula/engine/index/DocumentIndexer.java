package com.nebula.engine.index;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.nebula.analysis.Analyzer;
import com.nebula.analysis.token.Token;
import com.nebula.document.mapping.FieldMapping;
import com.nebula.document.mapping.IndexMapping;
import com.nebula.document.model.Document;
import com.nebula.document.model.Field;
import com.nebula.engine.document.DocumentIdRegistry;
import com.nebula.index.InvertedIndex;
import com.nebula.index.document.InternalDocId;

public final class DocumentIndexer {
	private final IndexMapping mapping;
	private final Analyzer analyzer;
	private final InvertedIndex invertedIndex;
	private final DocumentIdRegistry idRegistry;

	public DocumentIndexer(IndexMapping mapping, Analyzer analyzer, InvertedIndex invertedIndex,
			DocumentIdRegistry idRegistry) {
		if (mapping == null || analyzer == null || invertedIndex == null || idRegistry == null) {
			throw new IllegalArgumentException("Indexer dependencies cannot be null");
		}
		this.mapping = mapping;
		this.analyzer = analyzer;
		this.invertedIndex = invertedIndex;
		this.idRegistry = idRegistry;
	}

	public void index(Document document) {
		// validate document
		mapping.validate(document);

		// assign an internal id
		InternalDocId internalId = idRegistry.assign(document.getId());

		// process each fields and only index those which are eligible
		for (Field field : document.getFields()) {
			FieldMapping fieldMapping = mapping.getField(field.name());

			if (!fieldMapping.indexed()) {
				continue;
			}

			switch (field.type()) {
			case TEXT -> indexTextField(field, internalId);
			case KEYWORD -> indexKeywordField(field, internalId);
			default -> throw new UnsupportedOperationException(
					"Numeric/boolean indexing is not implemented yet: " + field.name());
			}
		}
	}

	private void indexTextField(Field field, InternalDocId internalId) {
		String value = (String) field.value();
		List<Token> tokens = analyzer.analyze(value);

		addTokens(field.name(), internalId, tokens);
	}

	private void indexKeywordField(Field field, InternalDocId internalId) {
		String value = (String) field.value();
		Token token = new Token(value, 0, 0, value.length());

		addTokens(field.name(), internalId, List.of(token));
	}

	private void addTokens(String fieldName, InternalDocId internalId, List<Token> tokens) {
		Map<String, List<Integer>> positionMap = new LinkedHashMap<>();

		for (Token token : tokens) {
			positionMap.computeIfAbsent(token.term(), key -> new ArrayList<>()).add(token.position());
		}
		positionMap.forEach((term, positions) -> {
			invertedIndex.addPosting(fieldName, term, internalId, positions.size(), positions);
		});

	}

}
