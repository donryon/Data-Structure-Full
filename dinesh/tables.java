package dinesh;
import java.util.*;
public class tables {
	public static void main (String []args) {
		Scanner r=new Scanner(System.in);
		int g=r.nextInt();
		for (int i=1;i<=10;i++) {
			System.out.println(g+" x "+i+" = "+g*i);
		}
		r.close();
	}
}
