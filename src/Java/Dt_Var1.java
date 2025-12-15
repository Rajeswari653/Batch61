package Java;

public class Dt_Var1 {
		int  b = 20; //--instance var
	static int empid = 101;
	//Non-static methods
	public void m1() {
	// DT  Var  VV-- Represent the data
		int a = 10; //--Local var
		System.out.println("M1 Executed");
//	                    int  string
		System.out.println(a + "is local var");
		System.out.println(empid + " is static var");
	}
	public void m2() {
		System.out.println("M2 Executed");
		System.out.println(b + " is instance var");
		System.out.println(empid + " is static var");
	}
	public void m3() {
		System.out.println("M3 Executed");
		System.out.println(b + " is instance var");
	}
	//---static methods
	public static void st() {
	System.out.println("Static Method Executed");
	}
	public static void main(String args[]) {
		System.out.println("main method executed");
	//Non-static Methods : Access by using object
		Dt_Var1   m = new Dt_Var1();
		m.m1();
		m.m2();
		m.m3();
	System.out.println("===========");
	//Static methods : Access by using class name
		Dt_Var1.st();
	}
	}