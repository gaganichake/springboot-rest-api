package com.examples.controller;

import com.examples.repository.BookRepository;
import com.examples.resource.Book;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/book")
public class BookController {

	private final BookRepository bookRepository;

	// Constructor injection
	public BookController(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	@RequestMapping(path = "all", method = RequestMethod.GET)
	public Iterable<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	@PostMapping
	public Book addBook(@RequestBody com.examples.dto.Book book) {
		return bookRepository.save(new Book(book.getAuthor(), book.getTitle()));
	}
}
