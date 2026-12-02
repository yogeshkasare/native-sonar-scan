public class HelloWorld {

    public static void main(String[] args) {
        System.out.println("Hello SonarQube!");

        checkNumber(10);
        checkNumber(-5);
    }

    public static void checkNumber(int number) {
        if (number > 0) {
            System.out.println("Positive number");
        } else {
            System.out.println("Negative number");
        }
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
}
