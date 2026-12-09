import java.util.Scanner;

public class program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        long num = sc.nextLong();
        long maximum = num;
        long minimum = num;

        for (int i = 1; i < N; i++) {
            num = sc.nextLong();

            if (num > maximum) {
                maximum = num;
            }

            if (num < minimum) {
                minimum = num;
            }
        }

        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);

        sc.close();
    }
}

