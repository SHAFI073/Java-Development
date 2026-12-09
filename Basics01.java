//Sum of a & b
import java.util.*;
public class Basics01{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num : ");
        int a = sc.nextInt();
        System.out.println("Enter second num : ");
        int b = sc.nextInt();
        int sum = a + b;

        System.out.println("Total is : "+sum);
        sc.close();

    }
}