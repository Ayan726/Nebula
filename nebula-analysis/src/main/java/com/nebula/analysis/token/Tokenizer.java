package com.nebula.analysis.token;

import java.util.List;

public interface Tokenizer {
	List<Token> tokenize(String text);
}
