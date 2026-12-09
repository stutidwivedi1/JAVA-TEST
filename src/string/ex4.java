import java.util.*;
public class ex4 {
    static final int MOD = 1000000007;

    public static int countRoutes(int n, int[] noFly) {
        boolean[] blocked = new boolean[n + 1];

        for (int checkpoint : noFly) {
            if (checkpoint >= 0 && checkpoint <= n) {
                blocked[checkpoint] = true;
            }
        }

        int[] dp = new int[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            if (blocked[i]) {
                dp[i] = 0;
            } else {
                long ways = 0;

                if (i >= 1)
                    ways += dp[i - 1];

                if (i >= 2)
                    ways += dp[i - 2];

                if (i >= 3)
                    ways += dp[i - 3];

                dp[i] = (int)(ways % MOD);
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 6;
        int[] noFly = {2, 5};

        System.out.println(countRoutes(n, noFly));
    }
}