import java.util.*;
public class PassFail {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks : ");
        int marks = sc.nextInt();
        String result = ( marks >= 33 ) ? "Pass" : "Fail" ;
        System.out.print(marks+" and you are "+result);
        sc.close();
    }
}
