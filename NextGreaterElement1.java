
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.Scanner;
public class NextGreaterElement1 {
    public int[] nextGreaterElement(int[] nums1,int[] nums2){
        Stack<Integer> st=new Stack<>();
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=nums2.length-1;i>=0;i--){
            while(!st.isEmpty() && nums2[i]>st.peek()) st.pop();
            if(st.isEmpty()){
                mp.put(nums2[i],-1);
            }else{
                mp.put(nums2[i],st.peek());
            }
            st.push(nums2[i]);
        }
        
        for(int i=0;i<nums1.length;i++){
           nums1[i]=mp.get(nums1[i]);
        }
        return nums1; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NextGreaterElement1 sol = new NextGreaterElement1();

        // Input for nums2
        System.out.print("Enter size of nums2: ");
        int n2 = sc.nextInt();
        int[] nums2 = new int[n2];
        System.out.println("Enter elements of nums2:");
        for (int i = 0; i < n2; i++) {
            nums2[i] = sc.nextInt();
        }

        // Input for nums1
        System.out.print("Enter size of nums1 (subset of nums2): ");
        int n1 = sc.nextInt();
        int[] nums1 = new int[n1];
        System.out.println("Enter elements of nums1:");
        for (int i = 0; i < n1; i++) {
            nums1[i] = sc.nextInt();
        }

        int[] result = sol.nextGreaterElement(nums1, nums2);

        System.out.println("Next greater elements are:");
        for (int num : result) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}