package com.CRUDusingJPA.Service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CRUDusingJPA.Model.Library;
import com.CRUDusingJPA.Repository.LibraryRepository;

@Service
public class LibraryService {

	@Autowired
	LibraryRepository libraryRepository;
	
	public List<Library> getBooks() {
		List<Library> books = new ArrayList<>();
		libraryRepository.findAll().forEach(book -> books.add(book));
		return books;
	}
	
	public Library getBookById(int id){
		return libraryRepository.findById(id).get();
		
	}
	
	public void newBookUpdate(Library library) {
		 libraryRepository.save(library);
	}
	
	public void update(int id, Library library) {
		 libraryRepository.save(library);
	}
	
	public void delete(int id) {
		 libraryRepository.deleteById(id);
	}
}
