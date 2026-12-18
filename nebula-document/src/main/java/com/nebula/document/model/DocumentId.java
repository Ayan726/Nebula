package com.nebula.document.model;

public record DocumentId(String value) {
	public DocumentId {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException("document id cannot be null or empty!");
		}
	}
}
