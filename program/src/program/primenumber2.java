package program;
import java.util.Scanner;
public class primenumber2 {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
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
		System.out.println("Not an Prime number");
	}
	}

}
