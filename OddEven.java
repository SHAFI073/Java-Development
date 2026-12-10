import java.util.*;
public class OddEven {
    public static void main(String[] args){
        //find the number if it is even or odd
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int num = sc.nextInt();
        if( num % 2 == 0){
            System.out.print("The num is even");

        }else{
            System.out.print("The number is odd");
        }
        sc.close();
    }
}
