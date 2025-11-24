package com.sa.inte;

public class MyThreadA implements Runnable {
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("*****ThreadA is running for "+(i+1)+" times");
		}
	}
}
