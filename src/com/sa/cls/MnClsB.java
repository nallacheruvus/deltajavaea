package com.sa.cls;

import java.io.PrintStream;

import com.sa.inte.AFace;
import com.sa.inte.IFaceF;

interface IFaceG{
	String retRev(String a);
}


public class MnClsB implements IFaceG {
	public static void main(String[] args) {
		IFaceF ff = () -> System.out.println("Trying from child interface class");
		ff.myAbstractMethod();
		ff.meth1();
		AFace.myMeth2();
		MnClsB obj=new MnClsB();
		String a=obj.retRev("Satish");
		System.out.println(a);
		IFaceG obja=new IFaceG() {
			@Override
			public String retRev(String a) {
				StringBuffer bf=new StringBuffer(a);//thread safety
				return bf.reverse().toString();
			}
		};
		System.out.println(obja.retRev("Satish"));
		IFaceG objb=(String j)->(new StringBuilder(j)).reverse().toString();
		System.out.println(objb.retRev("Satish"));
		//no param,one param,multi param
		
	}

	@Override
	public String retRev(String a) {
		String h="";
		int i=a.length()-1;
		for (int j = i; j >=0; j--) {
			h+=a.charAt(j);
		}
		return h;
	}
}
