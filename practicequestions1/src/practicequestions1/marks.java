package practicequestions1;
import java.util.Scanner;
public class marks {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
	int ta=scan.nextInt();
	int en=scan.nextInt();
	int ma=scan.nextInt();
	int sc=scan.nextInt();
	int ss=scan.nextInt();
	int total=(ta+en+ma+sc+ss);
	int average=total/5;
 System.out.println("the average is" +average);
if(average<35) {
	System.out.println("Additional class is needed");
}else {
	System.out.println("You are good to go");
}
	}

}
