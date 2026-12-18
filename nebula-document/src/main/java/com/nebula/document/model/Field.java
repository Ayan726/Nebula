package com.nebula.document.model;

public record Field(String name, FieldType type, Object value) {

	public Field {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Field name cannot be null or empty");
		}
		if (type == null) {
			throw new IllegalArgumentException("Field type cannot be null");
		}

		if (value == null) {
			throw new IllegalArgumentException("Field value cannot be null");
		}

		boolean valid = switch (type) {
		case TEXT, KEYWORD -> value instanceof String;
		case INTEGER -> value instanceof Integer;
		case LONG -> value instanceof Long;
		case FLOAT -> value instanceof Float;
		case DOUBLE -> value instanceof Double;
		case BOOLEAN -> value instanceof Boolean;
		};

		if (!valid) {
			throw new IllegalArgumentException("Invalid value type for field: " + name);
		}
		
		
	}
}
