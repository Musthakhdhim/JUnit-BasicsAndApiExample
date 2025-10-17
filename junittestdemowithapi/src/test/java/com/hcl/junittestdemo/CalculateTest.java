package com.hcl.junittestdemo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculateTest {
	Calculate c;
	
	@BeforeAll
	public static void setUpClass() {
		System.out.println("set up calss first called");
	}
	
	@BeforeEach
	public void setUp() {
		c=new Calculate();
		System.out.println("set up called");
	}
	
	@Test
	public void addTest() {
		System.out.println("add called");
		assertEquals(20, c.add(10,5,4,1));
	}
	
	@Test
	public void addMuliply() {
		System.out.println("muliply called");
		assertEquals(20, c.muliply(5,4));
	}

	@AfterEach
	public void tearDown() {
		c=null;
		System.out.println("tear down called");
	}
}
