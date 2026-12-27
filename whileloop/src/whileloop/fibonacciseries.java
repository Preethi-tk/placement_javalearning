//next number=previous + current number
package whileloop;
import java.util.Scanner;
public class fibonacciseries {

	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);	
       int num=scan.nextInt();
       int a=0;
		int b=1;
		int c;
		System.out.println("Fibonacci series : ");
		for(int i=1;i<=num;i++) {
			System.out.println(a);
		c=a+b;
		a=b;
		b=c;
		}
	}

}



