import java.util.*;
public class Nested{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //printng a right angle pattern
        System.out.print("Enter how many lines : ");
        int lines = sc.nextInt();
        for( int i = 0; i < lines; i++){//for lines
            for( int j = 0; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        sc.close();
    }
}