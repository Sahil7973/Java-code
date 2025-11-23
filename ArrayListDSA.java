import java.util.*;

public class ArrayListDSA {
    private static final int ArrayList = 0;

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        ArrayList<Integer> height1 = new ArrayList<>();
        // height.add(1);
        // height.add(8);
        // height.add(6);
        // height.add(2);
        // height.add(5);
        // height.add(4);
        // height.add(8);
        // height.add(3);
        // height.add(7);

        height.add(1);
        height.add(2);
        height.add(3);
        height.add(4);
        height.add(5);
        height.add(6);
        height.add(7);
        height.add(8);
        height.add(9);

        height1.add(10);
        height1.add(15);
        height1.add(17);
        height1.add(2);
        height1.add(5);
        height1.add(6);
        height1.add(7);
        height1.add(8);
        height1.add(9);

        // calculate_water(height);
        // System.out.println( storewater(height));
        // System.out.println(pairSum(height, 6));
        System.out.println(pairSum(height1, 92));
    }
    
    //brute force approach


    public static void calculate_water(ArrayList<Integer> height) {
        int n=height.size();
        int HW=0; // height of water
        int W =0; //width bwtween the two lines
        int WT = Integer.MIN_VALUE;//water trapped
        for(int i=0; i<n-1; i++){
            for(int j = i+1; j<n; j++){
                HW = Math.min(height.get(i), height.get(j));
                W = j-i;
                int Water = HW*W;
                if(Water>WT){
                    WT = Water;
                }
            }
            
        }
        System.out.println(WT);
    }
     //2 pointer approach 

     public static int storewater(ArrayList<Integer> height) {
        int maxWater = 0;
        int lp = 0;
        int rp= height.size()-1;
        while(lp<rp){
            int w = rp-lp;
            int h = Math.min(height.get(lp), height.get(rp));
            int currWater = h*w;
            maxWater = Math.max(maxWater, currWater);
            if(height.get(lp)< height.get(rp)){
                lp++;
            }
            else{
                rp--;
            }
        }
        return maxWater;
     }


     //**********************PAIR SUM PROBLEM BY OPTIMIZED APPROACH */
    public static boolean pairSum(ArrayList<Integer> height, int target){   
        int lp=0, rp = height.size()-1;
        while(lp < rp){
            
            if(height.get(lp) + height.get(rp) == target){
                return true;
            }
            if(height.get(lp) + height.get(rp) > target){
                rp--;
            }
            else{
                lp++;
            }
        }
        return false;
    }

    //*****************PAir sum  problem 2 with sorted array and rotated array */
    public static boolean pairSum2(ArrayList<Integer> height1, int target){
        int lp =0;
        int rp=0;
        for(int i=0; i<height1.size(); i++){
            if(height1.get(i)<height1.get(i-1)){
                lp = i;
                rp = i-1;
            }
        }
        while(lp != rp){
            if(rp == 0){
                rp = height1.size();
            }
            if(lp == height1.size()){
                lp=0;
            }
            if(height1.get(lp)+height1.get(rp) == target){
                return true;
            }
            else if(height1.get(rp) + height1.get(lp) <target){
                lp++;
                //or we can use lp = (lp+1)%n;
                //if we are using these cases then we don't have to use the above two if conditions
            }else{
                rp--;
                //or we can use rp = (n+rp-1)%n;
            }
        }
        return false;
    }
    
}




