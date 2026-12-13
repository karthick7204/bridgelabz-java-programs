public class EvenOrOdd {

    public static String checkEvenOrOdd(int n) {
        return (n % 2 == 0) ? "Even" : "Odd";
    }

    public static void main(String[] args) {
        System.out.println(checkEvenOrOdd(7));  // Odd
        System.out.println(checkEvenOrOdd(-4)); // Even

    }
}