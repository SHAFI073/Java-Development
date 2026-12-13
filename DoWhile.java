import java.util.*;
public class DoWhile {
    public static void main(String[] args){
        //keep entering numbers till the user enters  multiple of 10
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Enter a number : ");
            int num = sc.nextInt();
            if( num % 10 == 0){
                break;
            }
            System.out.println(num);
        } while (true);
        System.out.println("You entered multiple of 10;");
        sc.close();
    }
}
