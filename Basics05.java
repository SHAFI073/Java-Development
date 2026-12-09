import java.util.*;
public class Basics05 {
    public static void main(String[] args){
        //make a bill 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the cost of the pencil : ");
        float pencil = sc.nextFloat();
        System.out.print("Enter the cost of the pen : ");
        float pen = sc.nextFloat();
        System.out.print("Enter the cost of the eraser :");
        float eraser = sc.nextFloat();

        float sum = pen+pencil+eraser;
        float tax = sum*0.18f;
        System.out.print("Total bill with 18% tax : "+sum+tax);
        sc.close();

    }
}
