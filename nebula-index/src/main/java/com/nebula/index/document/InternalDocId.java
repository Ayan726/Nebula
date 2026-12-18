package com.nebula.index.document;

public record InternalDocId(int value) {
	public InternalDocId {
		if (value < 0) {
			throw new IllegalArgumentException("Internal document ID cannot be negative");
		}
	}

}
