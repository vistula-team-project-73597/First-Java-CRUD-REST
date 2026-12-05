package com.example.crudwithvaadin;

public record CustomerInput(String firstName, String lastName) {

	public CustomerInput {
		firstName = requiredName(firstName, "firstName");
		lastName = requiredName(lastName, "lastName");
	}

	private static String requiredName(String value, String field) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(field + " is required");
		}
		String name = value.strip();
		if (name.length() > 255) {
			throw new IllegalArgumentException(field + " must be at most 255 characters");
		}
		return name;
	}
}
