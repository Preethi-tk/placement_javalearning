package program;
import java.util.Scanner;
public class sumoffactorial {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			int num=scan.nextInt();
			int fact=1;
			for(int j=1; j<=num;j++) {
			fact=fact*j;
		}
sum=sum+fact;
	}

        System.out.println(sum);
}
}