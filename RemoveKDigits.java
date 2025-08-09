import java.util.*;

public class RemoveKDigits{
    public static String removeKdigits(String num, int k) {
        int n = num.length();
        if (k == 0) return num;
        if (k == n) return "0";
        Stack<Character> s = new Stack<>();
        int index = 0;
        while (index < n) {
            while (k > 0 && !s.isEmpty() && s.peek() > num.charAt(index)) {
                s.pop();
                k--;
            }
            s.push(num.charAt(index++));
        }
        while (k-- > 0) s.pop();
        String smallest = "";
        while (!s.isEmpty()) smallest = s.pop() + smallest;
        while (smallest.length() > 1 && smallest.charAt(0) == '0')
            smallest = smallest.substring(1);
        return smallest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        int k = sc.nextInt();
        System.out.println(removeKdigits(num, k));
        sc.close();
    }
}
