package stringproject;
import java.util.Scanner;
public class Countstringshavingmorethan5characters {

	public static void main(String[] args) {
		int count = 0;

		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter size:");
		        int n = sc.nextInt();

		        String[] s = new String[n];

		        System.out.println("Enter strings:");

		        for (int i = 0; i < n; i++) {
		            s[i] = sc.next();
		        }


		        for (int i = 0; i < n; i++) {

		            if (s[i].length() > 5)
		                count++;
		        }

		        System.out.println("Count: " + count);
		    }
		}