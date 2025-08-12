package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector; 

public class Interface_class {
	public static void main (String[]args) {
		LinkedList<Integer>l1=new LinkedList<>();
		for (int i=0;i<10;i++) {
			l1.add(i);
		}
		System.out.println(l1);
		Iterator<Integer>j=l1.iterator();
		//right hand side interface and left method
		while(j.hasNext()) {
			System.out.println(j.next());
			
		}
		for (Integer i:l1) System.out.println(i);
	}
}