import java.util.*;

public class SumOfSubarrayMinimums {
    public static int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long mod = 1_000_000_007;

        int[] left = new int[n];   // distance to previous smaller
        int[] right = new int[n];  // distance to next smaller

        Stack<Integer> stack = new Stack<>();

        // Pass 1: Find left[]
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                left[i] = i + 1; // can extend all the way to start
            } else {
                left[i] = i - stack.peek();
            }
            stack.push(i);
        }

        // Clear stack for next pass
        stack.clear();

        // Pass 2: Find right[]
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                right[i] = n - i; // can extend all the way to end
            } else {
                right[i] = stack.peek() - i;
            }
            stack.push(i);
        }

        // Calculate sum of contributions
        long sum = 0;
        for (int i = 0; i < n; i++) {
            long contrib = (long) arr[i] * left[i] * right[i];
            sum = (sum + contrib) % mod;
        }

        return (int) sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read size
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(sumSubarrayMins(arr));
    }
}
