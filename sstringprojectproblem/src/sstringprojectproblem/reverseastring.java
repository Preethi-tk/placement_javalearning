package sstringprojectproblem;

public class reverseastring {

	public static void main(String[] args) {
		//StringBuffer s= new StringBuffer("Preethi Tamilmani");
		//System.out.println(s.reverse());		
		//}
	//}

//another method
		
		String s="Preethi Tamilmani";
		for(int i=s.length()-1;i>=0;i--) {
			System.out.print(s.charAt(i));	
		}
		
}
}