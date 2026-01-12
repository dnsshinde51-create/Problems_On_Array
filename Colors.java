package secondway_Dynamic;

import java.util.Scanner;

public class Colors {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Favourite Colours");
		char[] colors = new char[5];
		
		for(int i = 0; i < colors.length; i++) {
			colors[i] = sc.next().charAt(0);
			
		}
		
		for(int i = 0; i < colors.length; i++) {
			System.out.println(colors[i]);
		}
	}

}
