public class Step02{
    public static void main(String[] args){
        //in this we'll see how java stores negative and floating point numbers
        float f1 = 8.125f; //OP: 8.12500000000000000000
        System.out.printf("%.20f%n", f1);
        //but 
        float f2 = 0.7f; //OP: 0.69999998807907100000
        System.out.printf("%.20f%n", f2);
        //both are differnt OUTPUT
    }
}