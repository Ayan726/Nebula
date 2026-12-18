package com.nebula.engine.index;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.nebula.document.mapping.IndexDefinition;

final class IndexRegistry {
	private final ConcurrentHashMap<String, IndexDefinition> indexes = new ConcurrentHashMap<>();

	void register(IndexDefinition definition) {
		if (definition == null) {
			throw new IllegalArgumentException("Index definition cannot be null");
		}

		IndexDefinition existing = this.indexes.putIfAbsent(definition.getName(), definition);

		if (existing != null) {
			throw new IllegalStateException("Index already exists");
		}
	}

	Optional<IndexDefinition> get(String name) {
		return Optional.ofNullable(this.indexes.get(name));
	}

	boolean exists(String name) {
		return this.indexes.containsKey(name);
	}

	boolean remove(String name) {
		return this.indexes.remove(name) != null;
	}
}
