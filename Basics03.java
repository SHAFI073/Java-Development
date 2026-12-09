import java.util.*;
public class Basics03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        int sum = num1+num2+num3;
        int average = sum / 3;
        System.out.print("The average of three numbers is : "+average);
        sc.close();
    }
}
