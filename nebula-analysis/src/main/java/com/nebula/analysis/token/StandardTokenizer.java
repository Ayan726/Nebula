package com.nebula.analysis.token;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StandardTokenizer implements Tokenizer {
	private static final Pattern TOKEN_PATTERN = Pattern.compile("[\\p{L}\\p{N}]+");
	
	@Override
	public List<Token> tokenize(String text) {
		if (text == null || text.isBlank()) {
			return List.of();
		}

		List<Token> tokens = new ArrayList<>();
		Matcher matcher = TOKEN_PATTERN.matcher(text);

		int pos = 0;

		while (matcher.find()) {
			String term = matcher.group();

			tokens.add(new Token(term, pos, matcher.start(), matcher.end()));

			pos++;
		}
		return List.copyOf(tokens);
	}

}
