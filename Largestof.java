import java.util.*;
public class Largestof {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //printing largets if three numbers
        System.out.println("Enter the three numbers : ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        if( num1 > num2 && num1 > num3){
            System.out.print(num1+" is greater than"+num2+" & "+num3);
        }else if( num2 > num1 && num2 > num3){
            System.out.print(num2+" is gretar than "+num1+" & "+num3);
        }else{
            System.out.print(num3+" is greater than "+num1+" & "+num2);
        }
        sc.close();
        

    }
}
