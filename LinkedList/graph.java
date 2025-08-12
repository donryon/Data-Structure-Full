package LinkedList;

public class graph {
	static int [][]matrix ;
	static int vertices;
	public graph (int vert) {
		vertices =vert;
		matrix =new int [vertices][vertices];
		
	}
	public static void print () {
		for (int i=0;i<vertices;i++) {
			for (int j=0;j<vertices;j++) {
				System.out.println(matrix [i][j]+" ");
			}
			System.out.println( );
			
		}
	}
}
