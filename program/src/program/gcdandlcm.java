package program;
import java.util.Scanner;
public class gcdandlcm {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		int x=a;
		int y=b;
		while(y!=0) {
			int temp=y;
			y=x%y;
			x=temp;
		}
	
		int gcd=x;
		int lcm=(a*b)/gcd;
		System.out.println(gcd);
		System.out.println(lcm);

	}

}
