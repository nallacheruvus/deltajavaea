package com.sa.cls;

import java.util.Comparator;

/**
 * Represents a person with an ID, name, and email.
 * This class also provides a custom comparator to compare two Person objects.
 */
public class Person implements Comparator<Person> {
	/**
	 * Default constructor.
	 */
	public Person() {
		// TODO Auto-generated constructor stub
	}
	/**
	 * Returns a string representation of the Person object.
	 *
	 * @return a string representation of the object.
	 */
	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", email=" + email + "]";
	}

	/**
	 * Constructs a new Person with the specified ID, name, and email.
	 *
	 * @param id    the person's ID
	 * @param name  the person's name
	 * @param email the person's email
	 */
	public Person(int id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}

	private int id;
	private String name;
	private String email;

	/**
	 * Compares two Person objects based on their ID.
	 *
	 * @param o1 the first Person object to be compared.
	 * @param o2 the second Person object to be compared.
	 * @return 0 if the first person's ID is greater than the second person's ID, -1 otherwise.
	 */
	@Override
	public int compare(Person o1, Person o2) {
		if (o1.id > o2.id) {
			return 0;
		} else {
			return -1;
		}
	}
}
