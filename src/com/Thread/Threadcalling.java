package com.Thread;

public class Threadcalling {
	public static void main(String[] args) throws InterruptedException {
  MethodsinThread mt = new MethodsinThread();
  mt.start();
  
  MethodsinThread.demoInterrupt();
  MethodsinThread.demoIsAlive();
  MethodsinThread.demoJoin();
}
}