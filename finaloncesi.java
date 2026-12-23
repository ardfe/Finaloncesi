package package1;

import java.util.Random;
import java.util.Scanner;

public class finaloncesi {

	static String s = "";
	static int a = (int) ((Math.random() * 2) + 1);
	static Random r = new Random();
	static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) throws InterruptedException {
		for(int i = 100 ; i > 91 ; i--){
		kopuk();
		System.out.print("\r" + s);
		Thread.sleep(500);}
		
		if(a == 1) {
		kehribar(2,3,3);}
		else
			kehribar(2,3,4,5);
	}
	
	public static void kehribar(int a, int b , int c){
		int[][] array = new int[3][];
		array[1] = new int[1];
		System.out.print(java.util.Arrays.deepToString(array));
	}
	
	
	public static void kehribar(int a , int b ,int c , int d){
	int[][] array = new int[3][];
	array[1] = new int[1];
	System.out.print(java.util.Arrays.deepToString(array));}

	public static void kopuk() {
		switch (r.nextInt(1, 10)){

		case 1:
			s = s + "bitti ";
			break;

		case 2:
			s = s + "de ";
			break;

		case 3:
			s = s + "ve ";
			break;

		case 4:
			s = s + "def ";
			break;

		case 5:
			s = s + "et ";
			break;

		case 6:
			s = s + "onu ";
			break;

		case 7:
			s = s + "dedi ";
			break;

		case 8:
			s = s + "yaptim ";
			break;

		case 9:
			s = s + "keysi ";
			break;
		}

	}
}