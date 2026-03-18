public class Knapsack01 {

    // Function to solve 0/1 Knapsack
    static int knapsack(int[] value, int[] weight, int capacity) {
        int n = value.length;

        // DP table
        int[][] dp = new int[n + 1][capacity + 1];

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {

                // If item can fit
                if (weight[i - 1] <= w) {

                    // Include or exclude item
                    dp[i][w] = Math.max(
                            value[i - 1] + dp[i - 1][w - weight[i - 1]],  // include
                            dp[i - 1][w]                                   // exclude
                    );
                }
                else {
                    // Item cannot fit, so skip
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][capacity];  // final answer
    }

    public static void main(String[] args) {
        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30 };
        int capacity = 50;

        int maxProfit = knapsack(value, weight, capacity);
        System.out.println("Maximum Profit = " + maxProfit);
    }
}
