package practicequestions1;
import java.util.Scanner;
public class nestedifcondition1 {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the age:");
	int age=scan.nextInt();
	System.out.print("Enter the salary:");
	int salary=scan.nextInt();
	if(salary >=25000 || age<=25) {
		System.out.print("Enter the loan amount:");
		int loan =scan.nextInt();
		if(loan <=50000) {
			System.out.println("You are eligible ");
		}else if(loan>=50000) {
			System.out.println("maximum amount is 50000");
			
		}
			
		
	}
	}

}
