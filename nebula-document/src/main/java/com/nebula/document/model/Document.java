package com.nebula.document.model;

import java.util.ArrayList;
import java.util.List;

public final class Document {
	private final DocumentId id;
	private final List<Field> fields;

	private Document(DocumentId docid, List<Field> fields) {
		this.id = docid;
		this.fields = List.copyOf(fields);
	}

	public DocumentId getId() {
		return id;
	}

	public List<Field> getFields() {
		return fields;
	}

	public static Builder builder(String docId) {
		return new Builder(new DocumentId(docId));
	}

	public static class Builder {
		private final DocumentId id;
		private final List<Field> fields = new ArrayList<>();

		private Builder(DocumentId id) {
			this.id = id;
		}

		public Builder addText(String name, String value) {
			fields.add(new Field(name, FieldType.TEXT, value));
			return this;
		}

		public Builder addKeyWord(String name, String value) {
			fields.add(new Field(name, FieldType.KEYWORD, value));
			return this;
		}

		public Builder addInteger(String name, int value) {
			fields.add(new Field(name, FieldType.INTEGER, value));
			return this;
		}

		public Builder addLong(String name, long value) {
			fields.add(new Field(name, FieldType.LONG, value));
			return this;
		}

		public Builder addFloat(String name, float value) {
			fields.add(new Field(name, FieldType.FLOAT, value));
			return this;
		}

		public Builder addDouble(String name, double value) {
			fields.add(new Field(name, FieldType.DOUBLE, value));
			return this;
		}

		public Builder addBoolean(String name, boolean value) {
			fields.add(new Field(name, FieldType.BOOLEAN, value));
			return this;
		}

		public Document build() {
			return new Document(this.id, this.fields);
		}
	}
}
