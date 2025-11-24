package com.sa.cls;

import java.util.Iterator;
import java.util.List;

import com.sa.inte.MyThread;
import com.sa.inte.MyThreadA;

public class MnClsC {
	public static void main(String[] args) {
		Runnable[] rArr=null;
		Runnable first=()->System.out.println("Thread1 is running");
		Runnable sec=()->System.out.println("Thread2 is running");
		Runnable third=()->System.out.println("Thread3 is running");
		Runnable four=()->System.out.println("Thread4 is running");
		Runnable five=()->System.out.println("Thread5 is running");
		rArr=new Runnable[] {first,sec,third,four,five};
//		for(Runnable r:rArr) {
//			r.run();
//		}
		Thread[] thrArr=new Thread[5];
		for(int i=0;i<5;i++) {
			thrArr[i]=new Thread(rArr[i]);
		}
		List<Thread> li=List.of(thrArr);//Convert an array to a list
		Iterator<Thread> itra=li.iterator();
		while(itra.hasNext()) {
			Thread t=(Thread) itra.next();
			t.start();
		}
	}

	private static void methB() {
		Runnable thrNew=()->System.out.println("New Thread is running");
		thrNew.run();
		Runnable thrNewA=()->{
			for(int i=0;i<10;i++) {
				System.out.println("(((((Thread2 is running for "+(i+1)+" times");
			}
		};
		thrNewA.run();
		Runnable thrNewB=()->{
			for(int i=0;i<10;i++) {
				System.out.println("@@@@@Thread2 is running for "+(i+1)+" times");
			}
		};
		Thread thrb=new Thread(thrNewB);
		thrb.setPriority(1);
		thrb.start();
		drawLine();
		Thread thrba=new Thread(()->System.out.println("Thread3 is running"));
		thrba.start();
		new Thread(()->System.out.println("Thread4 is running")).start();
	}

	private static void methA() {
		MyThread thra=new MyThread();
		thra.start();
		drawLine();
		MyThreadA thraa=new MyThreadA();
		thraa.run();
		drawLine();
		Thread thraaa=new Thread(new Runnable() {
				@Override
				public void run() {
					for(int i=0;i<10;i++) {
						System.out.println("$$$$$Thread2 is running for "+(i+1)+" times");
					}
				}
		});
		thraaa.start();
		drawLine();
		(new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=0;i<10;i++) {
					System.out.println("&&&&&Thread3 is running for "+(i+1)+" times");
				}
			}
		})).start();
		drawLine();
		Runnable thrb=new Runnable() {
			@Override
			public void run() {
				for(int i=0;i<10;i++) {
					System.out.println("######Thread4 is running for "+(i+1)+" times");
				}
			}
		};
		thrb.run();
		drawLine();
		(new Runnable() {
			@Override
			public void run() {
				for(int i=0;i<10;i++) {
					System.out.println("^^^^^^^Thread5 is running for "+(i+1)+" times");
				}
				
			}
		}).run();
	}
	
	private static void drawLine() {
		System.out.println("*".repeat(50));
	}
}
