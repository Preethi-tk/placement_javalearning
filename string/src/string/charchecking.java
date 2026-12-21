package string;

public class charchecking {

	public static void main(String[] args) {
		String name="Preethi";
		char ch='e';
		boolean found=false;
		for(int i=0; i<name.length(); i++) {
			if(name.charAt(i)==ch) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("Found");
		}else {
			System.out.println("Not found");
		}
	}

}
