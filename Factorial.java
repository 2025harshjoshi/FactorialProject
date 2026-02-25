public class Factorial {

    public static long findFactorial(int number) {
        long result = 1;

        for(int i = 1; i <= number; i++) {
            result = result * i;
        }

        return result;
    }

    public static void main(String[] args) {
        int num = 5;

        long answer = findFactorial(num);

        System.out.println("Factorial of " + num + " is: " + answer);
    }
}