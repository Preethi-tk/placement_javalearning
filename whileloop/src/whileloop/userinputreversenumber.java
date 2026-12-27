package whileloop;
import java.util.Scanner;
public class userinputreversenumber {

	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the number: ");
	int num=scan.nextInt();
	int rev=0;
	while(num!=0) {
		int digit=num%10;
		rev=rev*10+digit;
		num=num/10;
	}
		System.out.print(rev);
	

	}

}
