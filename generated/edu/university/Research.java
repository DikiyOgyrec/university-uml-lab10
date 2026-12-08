package edu.university;

import java.util.List;

public final class Research implements Printable {
	private final Person person;
	private final String field;
	private final java.util.Vector<Institute> institutes;
	private final java.util.Vector<Participation> participations;

	public Research(Person person, String field, java.util.List<Institute> institutes, java.util.List<Participation> participations) {
		throw new UnsupportedOperationException();
	}

	public String render() {
		throw new UnsupportedOperationException();
	}
}