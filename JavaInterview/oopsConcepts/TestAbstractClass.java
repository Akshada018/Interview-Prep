package oopsConcepts;

public abstract class TestAbstractClass implements Printer{
	
	public void print(int a) {
		System.out.println(a);
	}
	
	public final void setA() {
		System.out.println("Testing...");
	}
	
	
}
