package com.nebula.index;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.nebula.index.dictionary.TermDictionary;
import com.nebula.index.document.InternalDocId;
import com.nebula.index.posting.Posting;
import com.nebula.index.posting.PostingList;

public final class InvertedIndex {
	private final TermDictionary dictionary = new TermDictionary();

	private final ConcurrentMap<String, TermDictionary> fields = new ConcurrentHashMap<>();

	public void addPosting(String fieldName, String term, InternalDocId docId, int termFreq, List<Integer> positions) {
		if (fieldName == null || fieldName.isBlank()) {
			throw new IllegalArgumentException("Field name cannot be empty");
		}

		if (term == null || term.isBlank()) {
			throw new IllegalArgumentException("Term cannot be empty");
		}

		Posting posting = new Posting(docId, termFreq, positions);
		TermDictionary dictionary = fields.computeIfAbsent(fieldName, key -> new TermDictionary());
		PostingList postingList = dictionary.getOrCreate(term);

		postingList.add(posting);
	}

	public Optional<PostingList> search(String fieldName, String term) {

		TermDictionary dictionary = fields.get(fieldName);

		if (dictionary == null) {
			return Optional.empty();
		}

		return dictionary.get(term);
	}

	public int uniqueTermCount(String fieldName) {

		TermDictionary dictionary = fields.get(fieldName);

		return dictionary == null ? 0 : dictionary.size();
	}

	public int fieldCount() {
		return fields.size();
	}
}
