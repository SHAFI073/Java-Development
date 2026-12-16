public class MultiArr2 {
    public static void main(String[] args){
        //multi- Dimensiona; Array with different length
        int[][] arr = new int[3][];
        //the following are arrays:
        arr[0] = new int[1];
        arr[1] = new int[2];
        arr[2] = new int[3];
        //the follwing are their values;
        arr[0][0] = 42;

        arr[1][0] = 25;
        arr[1][1] = 36;

        arr[2][0] = 69;
        arr[2][1] = 65;
        arr[2][2] = 39;

        for( int row = 0; row < arr.length; row++){
            for( int col = 0; col < arr[row].length; col++){
                System.out.print(arr[row][col]+" ");
            }
            System.out.println();
        }
    }
}
