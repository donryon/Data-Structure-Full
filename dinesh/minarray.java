package dinesh;
import java.util.*;
public class minarray {
	public static void main (String []args) {
		Scanner ed=new Scanner(System.in);
		int a[]=new int[6];
		int len=a.length;
		int min=a[0];
		for (int i=0;i<len;i++) {
			if (a[i]<min) {
				System.out.println(min);
			}
		}
	}

}
