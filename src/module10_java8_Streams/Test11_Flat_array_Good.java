package module10_java8_Streams;

public class Test11_Flat_array_Good {
    
/*    public static void main(String[] args) {
        int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
        // flat array
        int[] flatArr = new int[arr.length * arr[0].length];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                flatArr[index++] = arr[i][j];
            }
        }
        // print flat array
        for (int i : flatArr) {
            System.out.print(i + " ");
        }
    }*/
static void main() {

    int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
    int arrFlatArr[] = new int[arr.length * arr[0].length];
    int index = 0;

    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[i].length;j++){
            arrFlatArr[index++] = arr[i][j];

        }
    }

    for(int x:arrFlatArr){
        System.out.print(x+" ");
    }
}
    
}
