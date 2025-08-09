import java.util.*;

public class AsteroidCollision{
    public static int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> stc = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (stc.isEmpty() || asteroids[i] > 0) {
                stc.push(asteroids[i]);
            } else {
                while (!stc.isEmpty() && stc.peek() > 0 && stc.peek() < Math.abs(asteroids[i])) {
                    stc.pop();
                }
                if (!stc.isEmpty() && stc.peek() == Math.abs(asteroids[i])) {
                    stc.pop();
                } else {
                    if (stc.isEmpty() || stc.peek() < 0) {
                        stc.push(asteroids[i]);
                    }
                }
            }
        }
        int[] res = new int[stc.size()];
        for (int i = stc.size() - 1; i >= 0; i--) {
            res[i] = stc.pop();
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] asteroids = new int[n];
        for (int i = 0; i < n; i++) {
            asteroids[i] = sc.nextInt();
        }
        int[] result = asteroidCollision(asteroids);
        for (int num : result) {
            System.out.print(num + " ");
        }
        sc.close();
    }
}
