import java.util.*;
public class Firstn {
    public static void main(String[] args){
        //printing first n natural numbers
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int counter = 1;
        if( num == 0){
            System.out.print("INVALID");
        }
        while( counter <= num){
            System.out.print(counter+" ");
            counter++;
        }
        sc.close();
    }
}
