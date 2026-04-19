package modeule02_2D_Arrays;

//2) coding question:-
//provided 4*4 matrix having sorted rows
//0 1 1 1
//0 0 1 1
//1 1 1 1
//0 0 0 0
//find the row number having maximum number of 1's present, optimized code



    public class Test02_Row_With_Maximum_Number_1_doubt {
        public static int rowWithMaxOnes(int arr[][]) {
            int m = arr.length;
            int n = arr[0].length;

            int maxRowIndex = -1; // To store the row index with max 1s
            int col = n - 1;      // Start from the last column (rightmost)

            for (int i = 0; i < m; i++) {
                while (col >= 0 && arr[i][col] == 1) {
                    maxRowIndex = i; // Update row index
                    col--;           // Move left to count more 1s
                }
            }

            return maxRowIndex; // Return the row index with maximum 1s
        }

        public static void main(String[] args) {
            int arr[][] = {
                    {0, 0, 0, 0},
                    {0, 0, 1, 1},
                    {0, 1, 1, 1},
                    {1, 1, 1, 1}
            };

            int ans = rowWithMaxOnes(arr);
            System.out.println("Row with maximum 1s: " + ans);
        }

    }





