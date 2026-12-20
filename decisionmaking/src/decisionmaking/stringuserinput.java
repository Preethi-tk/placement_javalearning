package decisionmaking;
import java.util.Scanner;
public class stringuserinput {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the string name 1:");
	String name1=scan.nextLine();
	System.out.print("Enter the string name 2:");
	String name2=scan.nextLine();
	if(name1.equals(name2)) {
		System.out.print("THE STRING NAMES ARE EQUAL");
	}else {
		System.out.print("THE STRING NAMES ARE NOT EQUAL");
	}
	}

}
