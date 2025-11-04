
public class MatrixDemo {
	
	public static void main(String[] args) {
		
		int mat[][]= {{0,1,2},{3,4,5},{6,7,8}};
		
		int n=mat.length;
		int m=mat[0].length;
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
				System.out.print(mat[i][j]+" ");
			}
			System.out.println();
		}
		// Matrix problem
		
	}

}
