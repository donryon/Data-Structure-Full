package NonLiner_Data_Structure;
import java.util.LinkedList;
import java.util.Queue;
class TNode{
	int data;
	TNode left,right;
	public TNode(int data) {
		this.data=data;
		left=right=null;
		
	}
}
public class binary_Tree {
	static TNode root;
	public static void insert (int data) {
		TNode node =new TNode(data);
		if (root ==null) {
			root=node;
		}else {
			
		}
	}
}
