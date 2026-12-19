package javabascis;
import java.util.Scanner;
public class q2 {
	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	String name=scan.nextLine();
	Double score=scan.nextDouble();
	scan.nextLine();
	String department=scan.nextLine();
	System.out.println("NAME:" +name);
	System.out.println("SCORE:" +score/10+"/10" );
	System.out.println("dept:" +department);
	}

}
