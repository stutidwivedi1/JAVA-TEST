import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String[] words = s.split(" ");
        String result = "";

        for (String word : words) {
            int i = 0;
            int j = word.length() - 1;

            while (i < j) {
                int a = word.charAt(i) - 'A' + 1;
                int b = word.charAt(j) - 'A' + 1;

                result += Math.abs(a - b);

                i++;
                j--;
            }

            if (i == j) {
                int middle = word.charAt(i) - 'A' + 1;
                result += middle;
            }
        }

        System.out.println(result);
        sc.close();
    }
}