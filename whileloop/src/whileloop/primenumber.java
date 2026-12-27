//A prime number is a number that is divisible by only two numbers: 1 and itself.
//2, 3, 5, 7, 11, 13, 17, 19
package whileloop;
import java.util.Scanner;
public class primenumber {

	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the number :");
	int num=scan.nextInt();
	boolean isprime=true;
	if(num<=1) {
		 isprime=false;
	}else {
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				isprime=false;
				break;
			}
		}
	}
	if(isprime) {
		System.out.println("Prime number");
	}else {
		System.out.println("not an prime number");
	}
	}
}