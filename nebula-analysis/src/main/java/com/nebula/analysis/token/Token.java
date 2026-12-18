package com.nebula.analysis.token;

public record Token(String term, int position, int startOffset, int endOffset) {
	public Token {
		if (term == null || term.isBlank()) {
			throw new IllegalArgumentException("Token term cannot be empty");
		}

		if (position < 0) {
			throw new IllegalArgumentException("Token position cannot be negative");
		}

		if (startOffset < 0 || endOffset < startOffset) {
			throw new IllegalArgumentException("Invalid token offsets");
		}
	}
}
