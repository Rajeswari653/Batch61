package Java;

public class Data_Variables {
	int  b = 20; //--instance variables
static int empid = 101;
public void m1() {
// DT  Var  VV-- Represent the data
	int a = 10; //--Local var
	System.out.println("M1 Executed");
	System.out.println(a);
	System.out.println(empid);
}
public void m2() {
	System.out.println("M2 Executed");
	System.out.println(b);
	System.out.println(empid);
}
public void m3() {
	System.out.println("M3 Executed");
	System.out.println(b);
}
public static void main(String args[]) {
	System.out.println("main method executed");
	Data_Variables   m = new Data_Variables();
	m.m1();
	m.m2();
	m.m3();
}
}

