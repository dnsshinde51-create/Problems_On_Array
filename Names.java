package secondway_Dynamic;

import java.util.Scanner;

public class Names {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Names");
		String[] names  = new String[4];
		
		for(int i = 0; i < names.length;i++) {
			names[i] = sc.nextLine();
		}
		
		for(int i = 0; i < names.length;i++) {
			System.out.println(names[i]);
		}
		
		
		
	}

}
