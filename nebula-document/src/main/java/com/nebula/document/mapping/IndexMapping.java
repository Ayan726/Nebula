package com.nebula.document.mapping;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import com.nebula.document.model.Document;

public class IndexMapping {
	private final Map<String, FieldMapping> fields;

	private IndexMapping(Map<String, FieldMapping> fields) {
		this.fields = Collections.unmodifiableMap(new LinkedHashMap<>(fields));
	}

	public FieldMapping getField(String name) {
		return fields.get(name);
	}

	public Map<String, FieldMapping> fields() {
		return fields;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private final Map<String, FieldMapping> fields = new LinkedHashMap<>();

		public Builder addField(FieldMapping fieldMapping) {
			if (fieldMapping == null) {
				throw new IllegalArgumentException("Field mapping cannot be null");
			}

			if (fields.containsKey(fieldMapping.name())) {
				throw new IllegalArgumentException("Duplicate field mapping: " + fieldMapping.name());
			}
			fields.put(fieldMapping.name(), fieldMapping);

			return this;
		}

		public IndexMapping build() {
			return new IndexMapping(this.fields);
		}
	}

	public void validate(Document doc) {
		if (doc == null) {
			throw new IllegalArgumentException("Document cannot be null");
		}
		
		for (var field : doc.getFields()) {
			FieldMapping mapping = this.fields.get(field.name());
			if (mapping == null) {
				throw new IllegalArgumentException("No mapping defined for field: " + field.name());
			}
			if (field.type() != mapping.type()) {
				throw new IllegalArgumentException("Field type mismatch for: " + field.name());
			}
		}
	}
}
