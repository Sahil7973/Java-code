public class arrayDSA {  //trapped water problem
    public static int trapped(int height[]){
        int n = height.length;
        //calculate left most boundary
        int leftMax[]= new int[n];
        leftMax[0] = height[0];
        for(int i=1; i<n; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
            
        }
         //calculate right most boundary
         int rightMax[]= new int[n];
         leftMax[n-1] = height[n-1];
         for(int i=n-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
            
         }
         int TW=0; // trapped water
         //water level = min(leftmax, rightmax)
         for(int i =0; i<n; i++){
            int WL = Math.min(leftMax[i], rightMax[i]);
        //trapped water= WL - Height[i]
        
        TW += WL - height[i];
         }

         System.out.println("trapped water = "+ TW);
         return TW;
    }
    public static void main(String args[]){
        int height[] = {4,2,0,6,3,2,5};
        trapped(height);
    }
    
}
