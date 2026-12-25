//sum of any two sides must be greater than the third side.

package switchcase;
import java.util.Scanner;
public class threesidesformatriangle {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		int c=scan.nextInt();
		if(a+b>c && a+c>b && b+c>a ) {
			System.out.println("Triangle is possible");
		}else {
			System.out.println("Triangle is not possible");
		}
	}

}
