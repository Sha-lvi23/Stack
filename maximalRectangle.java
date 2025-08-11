import java.util.*;

public class maximalRectangle {
    public static int maximalRectangle(char[][] matrix){
        if(matrix.length==0 || matrix==null || matrix[0].length==0) return 0;
             int cols=matrix[0].length;
             int[] heights=new int[cols+1];
             int maxArea=0;
         
             for(char[] currentRow:matrix){
                for(int i=0;i<cols;i++){
                    heights[i]=(currentRow[i]=='1'? heights[i]+1:0);
                }
                Stack<Integer> st=new Stack<>();
                for(int i=0;i<heights.length;i++){
                    while(!st.isEmpty() && heights[i]<heights[st.peek()]){
                        int h=heights[st.pop()];
                        int w=st.isEmpty() ? i:i-st.peek()-1;
                        maxArea=Math.max(maxArea,h*w);

                    }
                    st.push(i);
                }
            }
                return maxArea;
             }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.println("Enter number of rows:");
        int rows = sc.nextInt();
        System.out.println("Enter number of columns:");
        int cols = sc.nextInt();

        char[][] matrix = new char[rows][cols];
        System.out.println("Enter the binary matrix (0/1) row by row:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.next().charAt(0); // Read as char ('0' or '1')
            }
        }

        int result = maximalRectangle(matrix);
        System.out.println("Maximal Rectangle Area: " + result);

        sc.close();
    }
}