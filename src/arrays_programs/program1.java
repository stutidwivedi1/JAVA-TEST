import java.util.Scanner;
public class program1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] marks = new int[N];
        int total = 0;

        for (int i = 0; i < N; i++) {
            marks[i] = sc.nextInt();
            total += marks[i];
        }
        double average = (double) total / N;

        System.out.println("Total: " + total);
        System.out.println("average :" + average);

        sc.close();

    }
}




