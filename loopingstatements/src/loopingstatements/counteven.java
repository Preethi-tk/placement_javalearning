package loopingstatements;
import java.util.Scanner;
public class counteven {

	public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	int count=0;
	int a=scan.nextInt();
	int b=scan.nextInt();
	for(int i=a;i<=b; i++) {
		if(i%2==0) {	
		count++;
		
		}
		
	}
	System.out.println(count);

	}

}
