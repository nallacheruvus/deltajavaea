package com.sa.cls;

import com.sa.inte.BasCls;
import com.sa.inte.IFaceA;
import com.sa.inte.IFaceB;
import com.sa.inte.IFaceC;

interface IFaceE{
	void myMetha(int[] arr);
}

public class MnClsA {
	public static void main(String[] args) {
		int[] arr= {11,12,13,14,15};
		IFaceE face=(int[] arra)->{
			for(int a:arra) {
				System.out.println(a);
			}
		};
		face.myMetha(arr);
	}

	private static void myMethc() {
		MyClassC d=new MyClassC();
		String a=d.retCon("Satish", "N");
		System.out.println(a);
		//Anonymous
		IFaceC cc=new IFaceC() {
			@Override
			public String retCon(String a, String b) {
				return a+b;
			}
		};
		System.out.println(cc.retCon("Satish", "N"));
		//Complete anonymous impl
		String ab=new IFaceC() {
			@Override
			public String retCon(String a, String b) {
				return a+b;
			}
		}.retCon("Satish", "N");
		System.out.println(ab);
		//lambda(Inline function)
		//Functional programming
		IFaceC cca=(String af,String bf)->af+bf;
		System.out.println(cca.retCon("Satish", "N"));
		//Closures
		BasCls clsa=new BasCls() {
			@Override
			public void methAA() {
				System.out.println("Hai");
			}
		};
		clsa.setId(2112);
		clsa.setAname("Jayesh");
		System.out.println(clsa.getId());
		System.out.println(clsa.getAname());
		clsa.methAA();
	}

	private static void methC() {
		MyClassB b=new MyClassB();
		double retVal=b.retRoot(21);
		System.out.println("root is "+retVal);
	    IFaceB ba=new IFaceB() {
			
			@Override
			public double retRoot(int a) {
				return Math.sqrt(a);
			}
		};
		double retValB=new IFaceB(){
			@Override
			public double retRoot(int a) {
				return Math.sqrt(a);
			}
		}.retRoot(21);
		System.out.println(retValB);
		double retVala=ba.retRoot(21);
		System.out.println(retVala);
		IFaceB bb=(int a)->{
			return Math.sqrt(a);
		};
		System.out.println(bb.retRoot(21));
	}

	private static void methB() {
		IFaceA f=()->System.out.println("This is a test method using lambda");
		f.testMethA();
	}

	private static void methA() {
		MyClass c = new MyClass();
		c.testMethA();
		IFaceA a = new IFaceA() {
			@Override
			public void testMethA() {
				System.out.println("This is anon implementation of code");
			}
		};
		a.testMethA();
		new IFaceA() {
			@Override
			public void testMethA() {
				System.out.println("This is test");
				
			}
		}.testMethA();
	}

}
