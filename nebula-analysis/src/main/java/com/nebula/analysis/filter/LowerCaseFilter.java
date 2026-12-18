package com.nebula.analysis.filter;

import java.util.List;
import java.util.stream.Collectors;

import com.nebula.analysis.token.Token;

public final class LowerCaseFilter implements TokenFilter {
	@Override
	public List<Token> apply(List<Token> tokens) {
		if (tokens == null) {
			throw new IllegalArgumentException("Tokens cannot be null");
		}

		return tokens.stream().map(token -> new Token(token.term().toLowerCase(), token.position(), token.startOffset(),
				token.endOffset())).collect(Collectors.toUnmodifiableList());
	}
}
