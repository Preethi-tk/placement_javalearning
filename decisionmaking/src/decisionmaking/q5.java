package decisionmaking;
import java.util.Scanner;
public class q5 {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the income:");
	int income=scan.nextInt();
	if(income>7000) {
		System.out.println("Scholorship is available");
	}else {
		System.out.println("Not eligible for Scholorship");
	}
	}

}
