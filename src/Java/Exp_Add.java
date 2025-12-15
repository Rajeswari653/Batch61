package Java;
import java.util.Scanner;

public class Exp_Add{
public static void main(String agrs[]){
	int a = 50 , b = 50 , c ;
		System.out.println("Enter a = 50 & b = 50 value");
		Scanner sc = new Scanner(System.in);
		a = sc.nextInt();
		b = sc.nextInt();
		c = a+b;
		System.out.println("Addition of 2 numbers :" + c);
		
}
}
