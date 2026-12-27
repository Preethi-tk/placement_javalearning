package whileloop;

public class reversenumber {

	public static void main(String[] args) {
		int num=123; // num=12
		int rev=0;
		while(num!=0) {  //123!==0
			int digit=num%10;  // digit--->123%10=3
			rev=rev*10+digit;  //rev --->0*10+3 = 0+3 =3
			num=num/10; //num--> 123/10 =12;
		}
		System.out.print(rev);
	}

}
