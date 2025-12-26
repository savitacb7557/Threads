package com.tcs.training.threads;

public class MyRunnable implements Runnable{

	/*
	//as we are implementing Runnable interface, we have to override run() method
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Runnable Thread : "+i);
		try {
			Thread.sleep(500);
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}*/
	
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println(Thread.currentThread().getName()+i);
		try {
			Thread.sleep(500);
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}
}
