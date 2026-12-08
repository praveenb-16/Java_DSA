package day_2;

public class transpose_matrix {
	public static void main(String[] args) {
		int mat[][] = {{1,2,3},{4,5,6}};
		int rows = mat.length;
		int cols = mat[0].length;
		int transpose[][] = new int[cols][rows];
		
		System.out.println("Transposed Matrix");
		
		for(int i =0; i< cols; i++) {
			for(int j=0; j < rows; j++) {
				transpose[i][j] = mat[j][i];
				System.out.print(transpose[i][j]+ " ");
			}
			System.out.println();
		}
		
	}

}
