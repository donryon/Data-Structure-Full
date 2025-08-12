package dinesh;

import java.util.Scanner;

public class letter {
	public static void main (String []args) {
	Scanner sd=new Scanner(System.in);
	String str = sd.next();
	String[] letters = str.split("");
	for (String letter : letters) {
		System.out.print(letter + " ");
	
	}
	}
}


