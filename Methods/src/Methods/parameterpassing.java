package Methods;

public class parameterpassing {
static void change(int x) {
	x=100;
}
	public static void main(String[] args) {
	int a=10;  // a ooda value copy aaitu x ku pogum 
	change(a); 
	System.out.println(a);  // a 
	}

}
