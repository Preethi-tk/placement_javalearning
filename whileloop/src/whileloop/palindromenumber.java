// Palindrome number ---> 121 is 121(reverse panalaum same number varum)
//like, mom, dad, malayalam, odd

package whileloop;
import java.util.Scanner;
public class palindromenumber {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter the number:");
		int rev=0;
		int num=scan.nextInt();
		int original =num;
		while(num!=0) {
			int digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		if(original==rev) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not palindrome");
		}
	}

}
