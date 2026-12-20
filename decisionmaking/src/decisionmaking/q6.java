package decisionmaking;
import java.util.Scanner;
public class q6 {
public static void main(String[]agrs) {
	Scanner scan=new Scanner(System.in);
	System.out.print("Enter the number:");
int num=scan.nextInt();
if(num%3==0 && num%5==0) {
	System.out.println("The number is divisible by 3 and 5");
}else {
	System.out.println("The number is not divisible by 3 and 5");
}
}
}