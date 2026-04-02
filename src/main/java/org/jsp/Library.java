package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Library {
	@Value(value = "201")
	private int id;
	@Value(value = "Omkar")
	private String name;
	
	@Autowired
	Books book;

	public void libDetails() {
		System.out.println(id);
		System.out.println(name);
		if (book != null) {
			book.bookDetails();
		}
	}

}
