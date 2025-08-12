package dinesh;
import java.util.*;
public class character_change {
	public static void main(String[]args) {
		Scanner sd= new Scanner(System.in);
		String her=sd.next();		
		int len=her.length();
		System.out.println("length "+len);
		String red=sd.next();
		int fry=red.length();
		System.out.println("Length of second word "+fry);
		int sum=len + fry;
		System.out.println(sum);
		String ten=her.toUpperCase();
		System.out.println(ten);
	}
}