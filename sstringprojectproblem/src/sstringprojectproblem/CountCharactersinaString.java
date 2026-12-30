package sstringprojectproblem;

public class CountCharactersinaString {

	public static void main(String[] args) {
		int count=0;
		String s="Hello";
		for(int i=0;i<s.length();i++) {
			count++;	
		}
		
		System.out.println("Total characters:" +count);
	}

}
