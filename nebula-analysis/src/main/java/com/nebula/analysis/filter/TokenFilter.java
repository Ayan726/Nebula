package com.nebula.analysis.filter;

import java.util.List;

import com.nebula.analysis.token.Token;

public interface TokenFilter {
	List<Token> apply(List<Token> tokens);
}
