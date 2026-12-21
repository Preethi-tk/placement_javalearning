package string;

public class stringarray {

	public static void main(String[] args) {
		String s="Java, Python, C, Sql";
		String arr[]=s.split(","); //split is used to split the comma, collen, dot, slash,
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
