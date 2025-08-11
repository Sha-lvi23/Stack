import java.util.*;

public class LargestRectangleInHistogram{
    public static int largestRectangleArea(int[] heights){
        Stack<Integer> st=new Stack<>();
        int maxArea=0;
        int n=heights.length;
        for(int i=0;i<=n;i++){
            while(!st.isEmpty() && (i==n || st.peek()>=heights[i])){
                int height=heights[st.peek()];
                st.pop();
                int width;
                if(st.isEmpty()){
                    width=i;
                }else{
                    width=i-st.peek()-1;
                }
                maxArea=Math.max(maxArea,width*height);


                
            }
            st.push(i);
            }
            return maxArea;
        }
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int[] heights=new int[n];
            for(int i=0;i<n;i++){
                heights[i]=sc.nextInt();
            }
            int result=largestRectangleArea(heights);
            System.out.println(result);
            sc.close();
        }

    }
