package com.nebula.engine.document;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

import com.nebula.document.model.DocumentId;
import com.nebula.index.document.InternalDocId;

public final class DocumentIdRegistry {

	private final AtomicInteger sequence = new AtomicInteger(1);
	private final ConcurrentMap<DocumentId, InternalDocId> externalToInternal = new ConcurrentHashMap<>();

	public InternalDocId assign(DocumentId externalId) {
		if (externalId == null) {
			throw new IllegalArgumentException("Document ID cannot be null");
		}

		return externalToInternal.computeIfAbsent(externalId, id -> new InternalDocId(sequence.getAndIncrement()));
	}

	public InternalDocId get(DocumentId externalId) {
		return externalToInternal.get(externalId);
	}

	public int size() {
		return externalToInternal.size();
	}

}
