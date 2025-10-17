package com.hcl.junittestdemo;

import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.hcl.junittestdemo.entity.Book;
import com.hcl.junittestdemo.service.BookService;

import ch.qos.logback.core.status.StatusListener;
import netscape.javascript.JSObject;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;//get,post,put,delete
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.*;//is


@WebMvcTest
public class BookControllerTest {
	
	@Autowired
	MockMvc mockMvc;
	
	@MockitoBean
	BookService bookService;
	
	@Test
	public void testAddBook() throws Exception{
		Book book=new Book(1L,"harry",23,45.00);
		
		when(bookService.addBook(Mockito.any(Book.class))).thenReturn(book);
		
		mockMvc.perform(post("/")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"bookName\":\"harry\",\"price\":23,\"quantity\":45.00}"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.bookName",is("harry")))
		.andExpect(jsonPath("$.price", is(45.00)))
		.andExpect(jsonPath("$.quantity", is(23)));
	}
	
	
	@Test
	public void testGetAllBooks() throws Exception{
		List<Book> books=Arrays.asList(
				new Book(1L,"harry",20,34.00),
				new Book(2L,"potter",30,43.00)
				);
		
		when(bookService.getAllBooks()).thenReturn(books);
		
		mockMvc.perform(get("/all"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$[0].bookName", is("harry")))
		.andExpect(jsonPath("$[1].bookName", is("potter")));

	}
	
	@Test
	public void testGetById() throws Exception{
		Book book=new Book(1L,"harry",12,32.00);
		
		when(bookService.findBookById(1L)).thenReturn(book);
		
		mockMvc.perform(get("/1"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.bookName", is("harry")));
	}
	
	@Test
	public void testUpdateBook() throws Exception{
		Book book=new Book(1L,"harry",12,32.00);

		when(bookService.updateBook(Mockito.eq(1L), Mockito.any(Book.class))).thenReturn(book);
		
		mockMvc.perform(put("/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"bookname\":\"harry\",\"quantity\":12,\"price\":32.00}")).andExpect(status().isOk())
		.andExpect(jsonPath("$.bookName",is("harry")))
		.andExpect(jsonPath("$.price", is(32.00)));
	}
	
	@Test
	public void testDelete() throws Exception{
		doNothing().when(bookService).deleteBook(1L);
		
		mockMvc.perform(delete("/1")).andExpect(status().isOk());
	}
}
