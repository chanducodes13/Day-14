package com.codegnan.oopexample;

public class GarbageTest {
	protected void finalize() {
		System.out.println("garbage collector called finalize method");
	}

	public static void main(String[] args) {
		GarbageTest obj=new GarbageTest();
		obj=null;
		System.out.println("requesting garbage collection");
		System.gc();
		System.out.println("end of the main");

	}

}
