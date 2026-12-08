package edu.university;

import java.util.List;

public final class University implements Printable {
	private final String name;
	private final java.util.Vector<Faculty> faculties;
	private final java.util.Vector<Research> employees;
	private final java.util.Vector<Course> courses;

	public University(String name, java.util.List<Faculty> faculties, java.util.List<Research> employees, java.util.List<Course> courses) {
		throw new UnsupportedOperationException();
	}

	public String render() {
		throw new UnsupportedOperationException();
	}
}