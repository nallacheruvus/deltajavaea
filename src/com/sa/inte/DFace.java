package com.sa.inte;

public interface DFace extends BFace, CFace {
	@Override
	default void metha1() {
//		System.out.println("This is overidden interface meth");
		BFace.super.metha1();
	}
	static void metha2() {
		System.out.println("Static method of third interface");
	}
}
