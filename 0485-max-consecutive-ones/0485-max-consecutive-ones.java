class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxones=nums[0];
        int c=0;
        for(int x:nums){
            if(x==1){
                c++;
            }
            else{
                c=0;
            }
            maxones=Math.max(c,maxones);
        }
        return maxones;
    }
}