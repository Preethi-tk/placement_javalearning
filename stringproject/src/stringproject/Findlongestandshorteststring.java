package stringproject;
import java.util.Scanner;
public class Findlongestandshorteststring {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);
		        System.out.println("Enter size:");
		        int n = sc.nextInt();
		        String[] s = new String[n];

		        System.out.println("Enter strings:");

		        for (int i = 0; i < n; i++) {
		            s[i] = sc.next();
		        }

		        String longest = s[0];
		        String shortest = s[0];

		        for (int i = 1; i < n; i++) {

		            if (s[i].length() > longest.length())
		                longest = s[i];

		            if (s[i].length() < shortest.length())
		                shortest = s[i];
		        }

		        System.out.println("Longest: " + longest);
		        System.out.println("Shortest: " + shortest);
		    }
		}