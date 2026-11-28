
import java.math.BigInteger;
import java.util.Scanner;

public class RabbitProblem {

    public static BigInteger calculateRabbits(int months) {

        if (months <= 0) {
            return BigInteger.ZERO;
        }

        if (months == 1 || months == 2) {
            return BigInteger.ONE;
        }

        BigInteger previous = BigInteger.ONE;
        BigInteger current = BigInteger.ONE;

        for (int i = 3; i <= months; i++) {
            BigInteger next = previous.add(current);

            previous = current;
            current = next;
        }

        return current;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of months: ");
        int months = input.nextInt();

        if (months <= 0) {
            System.out.println("Please enter a positive number");
        } else {
            BigInteger rabbits = calculateRabbits(months);

            System.out.println("Month: " + months);
            System.out.println("Rabbit Pairs: " + rabbits);
        }

        input.close();
    }
}
