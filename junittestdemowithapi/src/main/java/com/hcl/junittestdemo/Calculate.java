package com.hcl.junittestdemo;

public class Calculate {
	public int add(int... number) {
		int result=0;
		
		for(int i:number) {
			result+=i;
		}
		return result;
	}
	
	public int muliply(int... number) {
		int result=1;
		
		for(int i:number) {
			result*=i;
		}
		return result;
	}
}

