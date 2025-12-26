package com.tcs.training.threads;

public class MyThread extends Thread{
	
	
	String name;
	
	MyThread(String name){
		this.name=name;
	}

	@Override
	public void run() {
		for(int i=0;i<5;i++) 
		//System.out.println("Thread is running..."+i);
			//System.out.println("Thread is running..."+Thread.currentThread().getName());
			System.out.println("Thread is running..."+this.name+" "+i);
	}
}
