package modeule02_2D_Arrays;

public class Test01_Convert_Single_Array_Into_2D_Array_Good {

    //O/P 1 2 3
    //    4 5 6





        public static void main(String[] args) {



            int arr[] = {4, 6, 3, 8, 5, 9};  // Given 1D array
            int rows = 2, cols = 3;          // Define dimensions of 2D array

            int[][] matrix = new int[rows][cols]; // Declare 2D array

            // Convert 1D to 2D
            int index = 0;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = arr[index++]; // Fill 2D array
                }
            }

            // Print the 2D array
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println(); // New line for row separation
            }
        }

    }


