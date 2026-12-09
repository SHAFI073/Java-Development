import java.util.*;
public class Basics02 {
    public static void main(String[] args) {
        //Area of a circle
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radious of the circle : ");
        float radious = sc.nextFloat();
        float area = 3.14f * radious * radious;
        System.out.println("the area of the circle : "+area);
        sc.close();
    }
}
