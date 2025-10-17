public class CountAndSumOfOdd {
    public static void main(String[] args) {
        int count = 0, sum = 0;

        for (int i = 1; i <= 50; i++) {
            if (i % 2 ==1) {
                count++;
                sum += i;
            }
        }

        System.out.println("Count = " + count);
        System.out.println("Sum = " + sum);
    }
}
