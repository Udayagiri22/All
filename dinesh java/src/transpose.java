
public class transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matrix = {
			    {1, 2, 3},
			    {4, 5, 6}
			};

			// Write code to print transpose:
			for(int i = 0; i < matrix[0].length; i++) {
			    for(int j = 0; j < matrix.length; j++) {
			        System.out.print(matrix[j][i] + " ");
			    }
			    System.out.println();

	}
	}
}


