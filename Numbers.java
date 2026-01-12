package secondway_Dynamic;

import java.util.Scanner;

public class Numbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Numbers");
		int[] num = new int [6];
		
		for(int i = 0; i < num.length;i++) {
			num[i] = sc.nextInt();
		}
		
		for(int i = 0; i < num.length;i++) {
			System.out.println(num[i]);
		}

		
	}		
	}
