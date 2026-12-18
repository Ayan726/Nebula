package com.nebula.index.dictionary;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.nebula.index.posting.PostingList;

public final class TermDictionary {
	private final ConcurrentMap<String, PostingList> dictionary = new ConcurrentHashMap<>();

	public PostingList getOrCreate(String term) {
		if (term == null || term.isBlank()) {
			throw new IllegalArgumentException("Term cannot be null or empty");
		}

		return dictionary.computeIfAbsent(term, key -> new PostingList());
	}

	public Optional<PostingList> get(String term) {
		if (term == null || term.isBlank()) {
			return Optional.empty();
		}
		return Optional.ofNullable(dictionary.get(term));
	}

	public int size() {
		return dictionary.size();
	}

	public Map<String, PostingList> entries() {
		return Map.copyOf(dictionary);
	}
}
