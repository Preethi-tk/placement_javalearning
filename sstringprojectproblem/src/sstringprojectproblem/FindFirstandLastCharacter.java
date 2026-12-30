package sstringprojectproblem;

public class FindFirstandLastCharacter {

	public static void main(String[] args) {
		String s="Programming";
		//System.out.println("First character:" +s.startsWith(s));   ---> true
		//System.out.println("Second character:" +s.endsWith(s));  ----> true
		System.out.println("First Character:" +s.charAt(0));
		System.out.println("Last Character:" +s.charAt(s.length()-1));
		}
				
	}


