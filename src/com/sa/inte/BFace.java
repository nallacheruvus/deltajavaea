package com.sa.inte;

public interface BFace {
	default void metha1() {
		System.out.println("This is coming from first interface");
	}
	static void metha2() {
		System.out.println("Static method of first interface");
	}
}
