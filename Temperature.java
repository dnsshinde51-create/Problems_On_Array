package secondway_Dynamic;

import java.util.Scanner;

public class Temperature {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Temperature");
		float[] temp = new float[3];
		
		for(int i = 0; i < temp.length; i++) {
			temp[i] = sc.nextFloat();
		}
		
		for(int i = 0; i < temp.length; i++) {
			System.out.println(temp[i]);
		}
	}

}
