package dev.partur.task7;

public class App {
    public static void main(String[] args) {
        try {
            int number = Integer.parseInt(args[0]);
            System.out.printf("🤙 %d have %d super primes%n", number, SuperPrimeCounter.countSuperPrimes(number));
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            System.out.println("Usage: ./gradlew run --args='<number in [1; 1000]>'");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
