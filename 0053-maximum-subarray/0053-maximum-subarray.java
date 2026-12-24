class Solution {
    public int maxSubArray(int[] nums) {
        // Kadane's Algo
        int maxi = nums[0];
        int sum=0;
        for(int x:nums){
            sum+=x;
            maxi=Math.max(sum,maxi);
            if(sum<0){
                sum=0;
            }
        }
        return maxi;
    }
}