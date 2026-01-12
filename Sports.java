package secondway_Dynamic;

import java.util.Scanner;

public class Sports {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Selected Sports");
		String[] sports = new String[3];
		
		for(int i = 0; i < sports.length; i++ ) {
			sports[i] = sc.nextLine();
		}
		
		for ( int i = 0; i < sports.length; i++) {
			System.out.println(sports[i]);
		}
		
	}
	
	

}
