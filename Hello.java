import java.util.*;
public class Hello {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //printing using while loop
        int counter = 1;
        while( counter <= 100){
            System.out.println(counter+".Hello");
            counter++;
        }
        sc.close();
    }
}
