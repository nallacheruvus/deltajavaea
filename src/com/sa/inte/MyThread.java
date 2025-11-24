package com.sa.inte;

public class MyThread extends Thread {
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread is running for "+(i+1)+" times");
		}
	}
}
