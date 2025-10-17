import java.util.Scanner;
public class WhileSumOfN {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n, i = 1, sum = 0;
        System.out.println("Enter a number: ");
        n = sc.nextInt();
        while (i <= n) {
            sum += i;
            i++;
        }
        System.out.println("The sum of first " + n + " natural numbers is: " + sum);
    }      
}
