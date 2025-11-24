package com.sa.inte;

@FunctionalInterface
public interface IFaceE {
    void myAbstractMethod();
    //default methods are also called as defender or virtual extension methods
    default void meth1() {
    	System.out.println("This is default method");
    }
    public static void meth2a() {
    	System.out.println("This is a static method");
    }
}