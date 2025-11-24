package com.sa.inte;

@FunctionalInterface
public interface IFaceF extends IFaceE,AFace {
	default void meth1() {
		System.out.println("This is default method a");
	}
}
