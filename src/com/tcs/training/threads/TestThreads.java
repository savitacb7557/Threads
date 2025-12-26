package com.tcs.training.threads;

public class TestThreads {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main thread is running...");
		MyThread t1=new MyThread("T1 -> ");
		MyThread t2=new MyThread("T2 -> ");
		
		//t1.run();
		//t2.run();
		//t1.setDaemon(true);
		//t2.setDaemon(true);
		
		t1.start();
		t2.start();
		
		for(int i=1;i<100;i++) {//it will multiple that 5000 seconds with this 100 and runs till that seconds
			try {
				Thread.sleep(50);//making main thread to sleep forcefully 
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Main thread is ending...");

	}

}
