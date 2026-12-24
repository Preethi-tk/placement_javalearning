package loopingstatements;
public class divisibleby5 {
	public static void main(String[] args) {
		int count=0;
	for(int i=1; i<=100; i++) {
		if(i%5==0) {
			System.out.println(i);
			count++;
		}
	}
	

	System.out.println("The number divisible by 5:" +count);
	}

}
