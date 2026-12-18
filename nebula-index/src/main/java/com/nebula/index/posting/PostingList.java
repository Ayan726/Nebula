package com.nebula.index.posting;

import java.util.ArrayList;
import java.util.List;

public final class PostingList {
	private final List<Posting> postings = new ArrayList<>();

	public void add(Posting posting) {
		if (posting == null) {
			throw new IllegalArgumentException("Posting cannot be null");
		}

		if (!postings.isEmpty()) {
			int lastId = postings.get(postings.size() - 1).internalDocId().value();
			int currId = posting.internalDocId().value();

			if (currId <= lastId) {
				throw new IllegalArgumentException("Postings must be added in increasing document ID order");
			}
		}

		postings.add(posting);

	}

	public List<Posting> postings() {
		return List.copyOf(postings);
	}

	public int size() {
		return postings.size();
	}

}
