package com.nebula.playground;

import java.util.List;

import com.nebula.analysis.Analyzer;
import com.nebula.analysis.filter.LowerCaseFilter;
import com.nebula.analysis.token.StandardTokenizer;
import com.nebula.document.mapping.FieldMapping;
import com.nebula.document.mapping.IndexDefinition;
import com.nebula.document.mapping.IndexMapping;
import com.nebula.document.model.Document;
import com.nebula.document.model.FieldType;

public class MappingDemo {
	public static void main(String[] args) {
		IndexMapping productMapping = IndexMapping.builder()
				.addField(new FieldMapping("name", FieldType.TEXT, true, true))
				.addField(new FieldMapping("brand", FieldType.KEYWORD, true, true))
				.addField(new FieldMapping("price", FieldType.DOUBLE, false, true)).build();
		IndexDefinition products = IndexDefinition.builder("products").mapping(productMapping).build();

		Analyzer analyzer = new Analyzer(new StandardTokenizer(), List.of(new LowerCaseFilter()));
		
		

		Document product = Document.builder("P101")

				.addText("name", "Apple iPhone 17")

				.addKeyWord("brand", "Apple")

				.addText("price", "79999.0")

				.build();

		// STEP 4: Display document details

		System.out.println("========== DOCUMENT ==========");

		System.out.println("Document ID: " + product.getId());

		product.getFields().forEach(field -> {
			System.out.println("Field: " + field.name() + " | Type: " + field.type() + " | Value: " + field.value());
		});

		// STEP 5: Validate document against index mapping

		System.out.println("\n========== VALIDATION ==========");

		try {

			products.getMapping().validate(product);

			System.out.println("Document successfully validated against index: " + products.getName());

		} catch (IllegalArgumentException exception) {

			System.out.println("Validation failed: " + exception.getMessage());
		}

	}
}
