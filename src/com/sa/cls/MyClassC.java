package com.sa.cls;

import com.sa.inte.IFaceC;

public class MyClassC implements IFaceC {
	@Override
	public String retCon(String a, String b) {
		return a.concat(b);
	}
}
