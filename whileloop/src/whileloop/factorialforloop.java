//factorial number
//5! ---> 5*4*3*2*1 =120 
package whileloop;
import java.util.Scanner;
public class factorialforloop {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter the number: ");
		int num=scan.nextInt();
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
		}
		System.out.print(fact);

	}

}
