public class Arr{
    public static void main(String[] args){
        //array basics
        int[] arr = new int[3];
        //arr[0] = 101;
        //arr[1] = 102;
        //arr[2] = 103;

        //System.out.print(arr[0]);
        //for( int i = 0; i < arr.length; i++){
        //    System.out.print(arr[i]+" ");
        //}
        int x = 101;
        for( int i = 0; i < arr.length; i++){
            arr[i] = x;
            x++;
        }

        for( int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }


    }
}