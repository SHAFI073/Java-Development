import java.util.*;
public class Star {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        for( int i = 0; i < num; i++){// for lines
            for( int s = 0; s < num; s++){//for printing * 
                System.out.print("*");
            }
            System.out.println();

        }
        sc.close();
    }
}
