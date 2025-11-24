package com.sa.inte;

public interface CFace {
	default void metha1() {
		System.out.println("This is coming from second interface");
	}
	static void metha2() {
		System.out.println("Static method of sec interface");
	}
}
