package stringproject;

public class Countstringsendingwithaparticularcharacter {

	public static void main(String[] args) {
		char ch = sc.next().charAt(0);
		int count = 0;

		for (int i = 0; i < n; i++) {
		    if (s[i].endsWith(ch + "")) {
		        count++;
		    }
		}
		System.out.println(count);

	}

}
