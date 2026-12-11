import java.util.*;
public class IncomeTaxCal {
    public static void main(String[] args){
        //Makin a Income Tax Calculator
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Salary : ");
        double income = sc.nextDouble();
        double tax = 0;
        if( income <= 500000){
            System.out.print(income+" Salary is Tax free");
        }else if( income > 500000 && income <= 1000000){
            System.out.println("Before Tax :"+income);
            tax = (income - 500000) * 0.20;
            System.out.print("The taxable amount is : "+tax);
        }else{
            System.out.println(income+" Salary before Tax");
            tax = 100000 + (income - 1000000 ) * 0.30;// here 1 lakh is added because it's already getting cut in 5 to 10 bracket
            System.out.print("The taxable amount : "+tax);//and it's always claculating the tax exceeding 10 lacs
        }
        sc.close();
    }
}
