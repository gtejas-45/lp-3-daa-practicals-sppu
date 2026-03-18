import java.util.*;

public class FractionalKnapsack {

    // Class to store value and weight of each item
    static class Item {
        int value, weight;
        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
        }
    }

    // Function to calculate maximum profit
    static double fractionalKnapsack(Item[] items, int capacity) {

        // Sort items based on value/weight ratio (descending)
        Arrays.sort(items, (a, b) -> {
            double r1 = (double) a.value / a.weight;
            double r2 = (double) b.value / b.weight;
            return Double.compare(r2, r1);     // r2 - r1 → for descending order
        });

        double maxProfit = 0.0;
        int remaining = capacity;

        for (Item item : items) {

            // If we can take the entire item
            if (item.weight <= remaining) {
                maxProfit += item.value;
                remaining -= item.weight;
            }
            // Otherwise take the fraction
            else {
                double fraction = (double) remaining / item.weight;
                maxProfit += item.value * fraction;
                break;  // Knapsack full
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        Item[] items = {
                new Item(60, 10),
                new Item(100, 20),
                new Item(120, 30)
        };

        int capacity = 50;

        double result = fractionalKnapsack(items, capacity);
        System.out.println("Maximum Profit = " + result);
    }
}
