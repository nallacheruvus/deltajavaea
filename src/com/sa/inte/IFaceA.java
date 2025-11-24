package com.sa.inte;

@FunctionalInterface
public interface IFaceA {
	public void testMethA();
	default void testB() {
		System.out.println("default method");
	}
	static void testc() {
		System.out.println("Static method");
	}
}
//only one method which is abstract
