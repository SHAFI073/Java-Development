import java.util.*;
public class Reverse {
    public static void main(String[] args){
        //Reverse a number
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int Originalnum = sc.nextInt();
        int num = Originalnum;
        int rev = 0;
        
        for( int i = num; i > 0; i = i/10){
            int div = i % 10;
            int lastDigit = div;
            rev = ( rev * 10) + lastDigit;
            
        }
        System.out.print(rev);
        sc.close();
        
    }
}
