package com.nebula.index.posting;

import java.util.List;

import com.nebula.index.document.InternalDocId;

public record Posting(InternalDocId internalDocId, int termFrequency, List<Integer> positions) {
	public Posting {
		if (internalDocId == null) {
			throw new IllegalArgumentException("Document ID cannot be null");
		}

		if (termFrequency <= 0) {
			throw new IllegalArgumentException("Term frequency must be positive");
		}

		if (positions == null || positions.size() != termFrequency) {
			throw new IllegalArgumentException("Positions must match term frequency");
		}
		positions = List.copyOf(positions);
	}
}
