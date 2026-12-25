//switch case ----> one input - Multiple possible choices.
//we need to execute different statements based on one variable's value.

package switchcase;
import java.util.Scanner;
public class day {

	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter the numbers from 1-7:");
	int n =scan.nextInt();
	switch(n) {
	case 1:
		System.out.println("Monday");
		break;
	case 2:
		System.out.println("Tuesday");
		break;
	case 3:
		System.out.println("Wednesday");
		break;
	case 4:
		System.out.println("Thursday");
		break;
	case 5:
		System.out.println("Friday");
		break;
	case 6:
		System.out.println("Saturday");
		break;
	case 7:
		System.out.println("Sunday");
		break;
	default:
			System.out.println("Invalid day");
	
	}

	}

}
