package com.nebula.document.mapping;

public final class IndexDefinition {
	private final String name;
	private final IndexMapping mapping;

	private IndexDefinition(String name, IndexMapping mapping) {
		this.name = name;
		this.mapping = mapping;
	}

	public String getName() {
		return this.name;
	}

	public IndexMapping getMapping() {
		return this.mapping;
	}

	public static Builder builder(String name) {
		return new Builder(name);
	}

	public static class Builder {
		private final String name;
		private IndexMapping mapping;

		public Builder(String name) {
			if (name == null || name.isBlank()) {
				throw new IllegalArgumentException("Index name cannot be null or empty");
			}

			this.name = name;

		}

		public Builder mapping(IndexMapping mapping) {
			if (mapping == null) {
				throw new IllegalArgumentException("Index mapping cannot be null");
			}
			this.mapping = mapping;
			return this;

		}

		public IndexDefinition build() {
			return new IndexDefinition(this.name, this.mapping);
		}
	}
}
