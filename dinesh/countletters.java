package dinesh;
import java.util.Scanner;
public class countletters {
	public static void main (String[]args) {
		Scanner fr=new Scanner(System.in);
		System.out.print("give a String for input : ");
		String rim=fr.next();
		int up=0;
		int low=0;
		int special=0;
		int grp=rim.length();
		for (int i=0;i<grp;i++) {
			char ch= rim.charAt(i);
			if (ch>='A' && ch <='Z'){
				up++;
			}else if(ch>='a'&& ch<='z') {
				low++;
			}else {
				special++;

			}
			
		}
		System.out.println("The number of uppercharacter "+up);
		System.out.println("The number of lowercharacter "+low);
		System.out.println("The number of specialcharacter "+special);	
	}

}
