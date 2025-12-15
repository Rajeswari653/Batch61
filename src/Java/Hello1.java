package Java;

public class Hello1 {
	public void m1() {
		System.out.println("M1 Executed");
	}
	public void m2() {
		System.out.println("M2 Executed");
	}
	public void m3() {
		System.out.println("M3 Executed");
	}
	//To start program execution
	public static void main(String args[]) {
		System.out.println("Main Method Executed");
		Hello1 m = new Hello1();
		m.m1();
		m.m3();
		m.m2();
	}
	}

