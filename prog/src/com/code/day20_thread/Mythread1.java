package com.code.day20_thread;

public class Mythread1 implements Runnable{

	@Override
	public void run() {
		try {
			
			for(int i=10;i>=1;i--) {
				
				System.out.println("Value of i in MyThread1 is: "+i);
				Thread.sleep(2000);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	
	
}
