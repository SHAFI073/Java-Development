import java.util.*;
public class Cal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number for calculation : ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("Choose the appropriate : '+','-','/','*','%'");
        char operator = sc.next().charAt(0);
        switch (operator) {
            case '+': System.out.print(num1+num2);
                break;
            case '-': System.out.print(num1-num2);
                break;
            case '/': System.out.print(num1/num2);
                break;
            case '*': System.out.print(num1*num2);
                break;
            case '%': System.out.print(num1%num2);
                break;        
            default:
                System.out.print("INVALID");
        }
        sc.close();

    }
}
