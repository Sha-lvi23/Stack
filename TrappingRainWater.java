import java.util.*;

public class TrappingRainWater {
    public int trap(int[] height){
        int n=height.length;
        if(n==0) return 0;
        int l=0;
        int r=n-1;
        int lMax=height[0];

        int rMax=height[n-1];
        int water=0;
        while(l<=r){
            if(height[l]<=height[r]){
                if(height[l]<lMax){
                    water+=lMax-height[l];
                }else{
                    lMax=height[l];
                }
                l++;
            }else{
                if(height[r]<rMax){
                    water+=rMax-height[r];
                }else{
                    rMax=height[r];
                }
                r--;
            }
        }
    
    return water;
}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    TrappingRainWater trw=new TrappingRainWater();
    System.out.println("Enter the number of elements in the height array: ");
    int n = sc.nextInt();
    int[] height = new int[n];
    System.out.println("Enter the elements of the height array: ");
    for(int i=0; i<n; i++){
        height[i] = sc.nextInt();
    }
    int result = trw.trap(height);
    System.out.println("The amount of water that can be trapped is: " + result);
    sc.close();
}
}

