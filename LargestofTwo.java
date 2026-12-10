import java.util.*;
public class LargestofTwo{
    public static void main(String[] args){
        //largest of two numbers
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers for evaluation : ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        if( num1 > num2){
            System.out.print(num1+" is geater than "+num2);
        }else{
            System.out.print(num2+" is greater than "+num1);
        }
        sc.close();
    }
}