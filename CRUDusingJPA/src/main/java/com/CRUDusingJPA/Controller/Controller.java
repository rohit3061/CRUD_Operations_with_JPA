package com.CRUDusingJPA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CRUDusingJPA.Model.Library;
import com.CRUDusingJPA.Service.LibraryService;

@RestController
@RequestMapping("/library")
public class Controller {

	@Autowired
	LibraryService libraryService;
	@GetMapping("/books")
	public List<Library> getAllBooks() {
		return libraryService.getBooks();
	}
	
	@GetMapping("/bookId/{id}")
	public Library getBook(@PathVariable("id") int id) {
		return libraryService.getBookById(id);
	}
	
	@PostMapping("/newBook")
	public String newBook(@RequestBody Library library) {
		libraryService.newBookUpdate(library);
		return "Book added";
	}
	
	@PutMapping("/updateBook/{id}")
	public String updateBook(@PathVariable("id") int id, @RequestBody Library library) {
		libraryService.update(id, library);
		return "Book updated";
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteBookById(@PathVariable("id") int id) {
		libraryService.delete(id);
		return "Book Deleted";
	}
}
