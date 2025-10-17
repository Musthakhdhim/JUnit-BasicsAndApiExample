package com.hcl.junittestdemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.junittestdemo.entity.Book;
import com.hcl.junittestdemo.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	BookRepository bookRepository;
	
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	public Book addBook(Book book) {
		return bookRepository.save(book);
	}
	
	public Book findBookById(Long id) {
		return bookRepository.findById(id).orElseThrow(
                ()->new RuntimeException("book not found with id: "+id)
        );
	}
	
	public Book updateBook(Long id, Book book) {
		Book existing=findBookById(id);
		
		existing.setBookName(book.getBookName());
		existing.setPrice(book.getPrice());
		existing.setQuantity(book.getQuantity());
		
		return bookRepository.save(existing);
	}
	
	public void deleteBook(Long id) {
		bookRepository.deleteById(id);
	}

}
