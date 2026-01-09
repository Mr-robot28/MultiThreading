package com.Thread;

public class MethodsinThread extends Thread{
	public void run() {
		System.out.println("this is the run method");
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
		
			e.printStackTrace();
		}
	}
	public static void demoJoin() throws InterruptedException {
        Thread t = new Thread(() -> {
            System.out.println("Child thread running");
        });
        t.start();
        t.join();
        System.out.println("Main thread resumes after join");
		
		
	}
	public static void demoInterrupt() {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        });
        t.start();
        t.interrupt();
    }
	 public static void demoIsAlive() {
	        Thread t = new Thread(() -> System.out.println("Running"));
	        System.out.println("Before start: " + t.isAlive());
	        t.start();
	        System.out.println("After start: " + t.isAlive());
	    }
	 public void demoName() {
	        this.setName("WorkerThread");
	        System.out.println("Thread name: " + this.getName());
	    }
}