package com.nebula.analysis;

import java.util.List;

import com.nebula.analysis.filter.TokenFilter;
import com.nebula.analysis.token.Token;
import com.nebula.analysis.token.Tokenizer;

public final class Analyzer {
	private final Tokenizer tokenizer;
	private final List<TokenFilter> tokenFilters;

	public Analyzer(Tokenizer tokenizer, List<TokenFilter> tokenFilters) {

		if (tokenizer == null) {
			throw new IllegalArgumentException("Tokenizer cannot be null");
		}

		if (tokenFilters == null) {
			throw new IllegalArgumentException("Filters cannot be null");
		}
		this.tokenizer = tokenizer;
		this.tokenFilters = List.copyOf(tokenFilters);
	}

	public List<Token> analyze(String text) {
		List<Token> tokens = tokenizer.tokenize(text);

		for (TokenFilter each : tokenFilters) {
			each.apply(tokens);
		}

		return List.copyOf(tokens);
	}
}
