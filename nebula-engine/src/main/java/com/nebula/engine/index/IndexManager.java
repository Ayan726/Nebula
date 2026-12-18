package com.nebula.engine.index;

import java.util.Optional;

import com.nebula.document.mapping.IndexDefinition;

public final class IndexManager {
	private final IndexRegistry registry;

	public IndexManager() {
		this.registry = new IndexRegistry();
	}

	public void createIndex(IndexDefinition definition) {
		this.registry.register(definition);
	}

	public Optional<IndexDefinition> getDefinition(String name) {
		return this.registry.get(name);

	}

	public boolean indexExists(String name) {
		return this.registry.exists(name);
	}

	boolean deleteIndex(String name) {
		return this.registry.remove(name);
	}

}
