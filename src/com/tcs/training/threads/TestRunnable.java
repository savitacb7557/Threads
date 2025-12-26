package com.tcs.training.threads;

public class TestRunnable {

	/*
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Main Thread Started");
		
		MyRunnable myRunnable = new MyRunnable();
		Thread thread=new Thread(myRunnable);
		Thread thread2=new Thread(myRunnable);
		thread.start();
		thread2.start();

		
		System.out.println("Main Thread Ended");
	}*/
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Main Thread Started");
		
		MyRunnable myRunnable = new MyRunnable();
		Thread thread=new Thread(myRunnable,"T1->");
		Thread thread2=new Thread(myRunnable,"T2->");
		thread.start();
		thread2.start();

		
		System.out.println("Main Thread Ended");
	}

}
