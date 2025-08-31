public class kadanes {
    public static void kadanes(int nums[]){ 
        // whenever currsum<0 then currsum = 0 in kadanes algorithm.
        int currentsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i = 0;i<nums.length;i++){
            currentsum = currentsum + nums[i];
            if(currentsum < 0){
                currentsum = 0;
            }
            maxsum = Math.max(currentsum,maxsum);
        }
        System.out.println("MAX SUM = " + maxsum);
    }
    public static void main(String[] args){
        int[] nums = {2,-3,-5,7,9,-6,-3};
        kadanes(nums);
    }
}
