@FunctionalInterface
interface NumberChecker {
    boolean check(int number);

    // Fixed:
    // A functional interface can have only one abstract method.
    // So printResult is removed.
}

public class LambdaFixTask {
    public static void main(String[] args) {

        NumberChecker isEven = number -> number % 2 == 0;

        System.out.println(isEven.check(10));
    }
}