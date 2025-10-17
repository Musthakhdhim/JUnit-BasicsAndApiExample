package com.hcl.junittestdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.junittestdemo.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long>{

}
