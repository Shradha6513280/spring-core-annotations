package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Books {
	@Value(value = "101")
	private int bid;
	@Value(value = "shradha")
	private String name;

	public void bookDetails() {
		System.out.println(bid);
		System.out.println(name);
	}
}
