package array;
import java.util.Scanner;
public class inputuser {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a[]=new int [5];
		System.out.print("Enter array elements :" );
for(int i=0; i<a.length;i++) {
	a[i]=scan.nextInt();
	System.out.println(a[i]);
}
	}

}