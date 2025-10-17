public class Operators {

    public static void main(String [] args){
        int a= 10;
        int b= 5;

        System.out.println("Addition: " + (a+b));
        System.out.println("subtraction: " + (a-b));
        System.out.println("Multiplication: " + (a*b));
        System.out.println("Division: " + (a/b));
        System.out.println("Mode: " + (a%b));

        System.out.println("a > b: " + (a>b));
        System.out.println("a==b: " +(a==b));

        System.out.println("(a > b) && (a < 20): " + ((a>b) && (a<20)));

        a += 5;
        System.out.println("After += :" +a);

        a++;
        System.out.println("After increment: " +a);
    }
}