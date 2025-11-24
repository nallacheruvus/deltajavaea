package com.sa.inte;


public interface AFace {
	default void myMeth1a() {
		System.out.println("This is default method");
	}
	static void myMeth2() {
		System.out.println("Iam static coming from other file");
	}
}
