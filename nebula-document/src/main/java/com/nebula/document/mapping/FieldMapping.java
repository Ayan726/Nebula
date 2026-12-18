package com.nebula.document.mapping;

import com.nebula.document.model.FieldType;

public record FieldMapping(String name, FieldType type, boolean indexed, boolean stored) {
	public FieldMapping {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Mapping field name cannot be empty");
		}
		if (type == null) {
			throw new IllegalArgumentException("Mapping field type cannot be null");
		}

		if (!indexed && !stored) {
			throw new IllegalArgumentException("A field must be indexed, stored, or both");
		}
	}
}
