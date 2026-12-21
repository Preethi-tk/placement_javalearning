package twodarray;
import java.util.Scanner;
public class sumofdiagonal {
	public static void main(String[] args) {
	int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
	int sum=0;
	for(int i=0; i<3; i++) {
		sum=sum +a[i][i];
	}
System.out.println("Sum is" + sum);
}
}