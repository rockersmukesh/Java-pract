package com.code.day20_thread;

public class ThreadMain {

	public static void main(String[] args) {
		Mythread1 tr1 = new Mythread1();
		
		Thread th1 = new Thread(tr1);
		
		Mythread2 th2 = new Mythread2();
//		Thread tr2 = new Thread(th2);
		
		Runnable t3 = ()->{
			try {
				Thread.sleep(4000);
				System.out.println("Thread with lambda expression");
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		};
		
		Thread th3 = new Thread(t3);
		
		th1.start();
		th2.start();
		th3.start();
		
	}

}
