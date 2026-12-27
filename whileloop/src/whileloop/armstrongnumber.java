// 153 --> cube of each digit and add the cube digit value ig we get same input value 
package whileloop;
import java.util.Scanner;
public class armstrongnumber {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter the number:");
		int num=scan.nextInt();
		int sum=0;
		int original= num;
		while(num!=0) {
		int digit=num%10;
		sum=sum+(digit*digit*digit);
		num=num/10;
		}
		if(sum==original) {
		System.out.println("Armstrog number");	
		}else {
			System.out.println("Not an armstrong number");
		}
	}

}
