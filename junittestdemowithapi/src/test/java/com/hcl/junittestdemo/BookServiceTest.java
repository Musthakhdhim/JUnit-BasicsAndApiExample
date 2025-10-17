package com.hcl.junittestdemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import com.hcl.junittestdemo.entity.Book;
import com.hcl.junittestdemo.repository.BookRepository;
import com.hcl.junittestdemo.service.BookService;

public class BookServiceTest {

	@Mock
	BookRepository bookRepository;
	
	@InjectMocks
	BookService bookService;
	
	@BeforeEach
	public void startUp() {
		MockitoAnnotations.openMocks(this);
	}
	
	@Test
	public void addBookTest() {
		Book book=new Book(null, "harry",10,23.00);
		
		when(bookRepository.save(book)).thenReturn(book);
		
		Book b1=bookService.addBook(book);
		
		assertEquals("harry",b1.getBookName());
		
		verify(bookRepository,times(1)).save(book);
		
	}
	
	@Test
	public void findBookByIdTest() {
		Book book=new Book(1L,"harry",20,34.00);
		
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
		
		Book book1=bookService.findBookById(1L);
		
		assertEquals("harry", book1.getBookName());
		
		verify(bookRepository,times(1)).findById(1L);
	}
	
	@Test
	public void findAllBooksTest() {
		List<Book> books=Arrays.asList(
				new Book(1L,"harry",20,34.00),
				new Book(2L,"potter",30,43.00)
				);
		
		when(bookRepository.findAll()).thenReturn(books);
		
		List<Book> all=bookService.getAllBooks();
		
		assertEquals(2, all.size());
		assertEquals("harry", all.get(0).getBookName());
		
		
		verify(bookRepository,times(1)).findAll();
	}
	
	@Test
	public void updateBookTest() {
		Book book=new Book(1L,"harry",23,13.00);
		Book updated=new Book(1l,"potter",34,56.00);
		
		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
		when(bookRepository.save(updated)).thenReturn(updated);
		
		Book book1=bookService.updateBook(1L, updated);
		
		assertEquals("potter",book1.getBookName());
		
		verify(bookRepository,times(1)).findById(1L);
		verify(bookRepository,times(1)).save(updated);
	}
	
	@Test
	public void deleteBookTest() {
	
		
		bookService.deleteBook(1L);
		verify(bookRepository,times(1)).deleteById(1L);
	}
}












