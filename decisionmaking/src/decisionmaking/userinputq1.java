package decisionmaking;
import java.util.Scanner;
public class userinputq1 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter the number:");
	int num1=scan.nextInt();
	if(num1%2==0) {
		System.out.println("The number is Even");
	}else {
		System.out.println("The number is odd");
	}

}
}