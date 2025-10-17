public class WhileFactorial {
    public static void main(String[] args) {   
        int n = 5, fact = 1, i=1;
        while(i <= n) {
            fact *= i;
            i++;
        }
        System.out.println("Factorial = " + fact);

    }
}
