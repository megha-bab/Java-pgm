public class Calculator {
    public static void main(String[] args){
        int a=10, b=5;
        char operator= '+';
        if(operator=='+'){
            System.out.println("Addition: " +(a+b));
        }else if(operator=='-'){
            System.out.println("Subtraction: " +(a-b));
        }else if(operator=='*'){
            System.out.println("Multiplication: " +(a*b));
        }else if(operator=='/'){
            System.out.println("Division: " +(a/b));
        }
        else{
            System.out.println("No operation");
        }
        
    }
}
