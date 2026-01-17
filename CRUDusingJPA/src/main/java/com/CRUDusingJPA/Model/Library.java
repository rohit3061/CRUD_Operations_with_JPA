package com.CRUDusingJPA.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="library")
public class Library {
	
	@Column
	private String books;
	@Id
	@Column
	private int id;
	public Library() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Library(String books, int id) {
		super();
		this.books = books;
		this.id = id;
	}
	public String getBooks() {
		return books;
	}
	public void setBooks(String books) {
		this.books = books;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "Library [books=" + books + ", id=" + id + "]";
	}
	
	
}
