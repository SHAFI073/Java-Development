import java.util.*;
public class Basics04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //area of a square
        System.out.print("Enter the length of a side : ");
        int side = sc.nextInt();
        int area = side*side;
        System.out.print("The area of the square is : "+area);
        sc.close();
    }
}
