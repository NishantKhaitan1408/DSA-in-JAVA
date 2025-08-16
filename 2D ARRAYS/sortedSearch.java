public class sortedSearch {
    public static boolean sortedSearch(int matrix[][],int key){
        int row = 0, col = matrix[0].length - 1;

        while(row<matrix.length && col >= 0){
            if(matrix[row][col] == key){
                System.out.println("found key at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]){
                 col--;
            } else{
                row++;
            }
        }
        System.out.println("key not found");
        return false;
    }
    
    public static boolean sortedSearch2(int matrix[][], int key){
        int row = matrix.length - 1;
        int col = 0;
        while( row >= 0 && col < matrix.length-1){
            if(matrix[row][col] == key){
                System.out.println("found key at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]){
                 row--;
            } else{
                col++;
            }
        }
        System.out.println("key not found");
        return false; 
    }

    public static void printMatrix(int matrix[][]){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int matrix[][] = {{10,20,30,40}, {15,25,35,45}, {27,29,37,48}, {32,33,39,50}};
        int key = 33;
        printMatrix(matrix);
        sortedSearch2(matrix, key);
    }
}
