public class trappedrainwater {
    public static int trappedrainwater(int height[]) {
        int n = height.length;
        if (n == 0) return 0;

        // Step 1: Calculate left max array
        int leftmax[] = new int[n];
        leftmax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftmax[i] = Math.max(height[i], leftmax[i - 1]);
        }
        // Step 2: Calculate right max array
        int rightmax[] = new int[n];
        rightmax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightmax[i] = Math.max(height[i], rightmax[i + 1]);
        }
        // Step 3: Calculate trapped water
        int trappedwater = 0;
        for (int i = 0; i < n; i++) {
            int waterlevel = Math.min(leftmax[i], rightmax[i]);
            trappedwater += waterlevel - height[i];
        }
        return trappedwater;
    }
    public static void main(String[] args) {
        int[] arr = {2,4,6,3,8,10};
        System.out.println(trappedrainwater(arr));
    }
}
