public class maxsub {
    public static void Maxsub(int nums[]){
        int CurSum = 0;
        int MaxSum = Integer.MIN_VALUE;
        for(int i = 0;i<nums.length;i++){
            for(int j = i;j<nums.length;j++){
                 CurSum = 0;
                 for(int k = i;k<=i;k++){
                    CurSum = CurSum+nums[k];
                 }
                 if(MaxSum<CurSum){
                    MaxSum = CurSum;
                 }
            }
            
        }
        System.out.println(MaxSum);
    }
    public static void main(String[] args){
        int[] arr = {25,65,78,54236};
        Maxsub(arr);
        }
}
