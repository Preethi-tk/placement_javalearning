package decisionmaking;
import java.util.Scanner;
public class mark35 {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the mark:");
	int mark=scan.nextInt();
	if(mark>35) {
		System.out.println("Pass");
	}else {
        System.out.println("Fail");
	}
}
}