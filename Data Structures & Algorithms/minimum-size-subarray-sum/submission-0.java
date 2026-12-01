class Solution {
    public int minSubArrayLen(int t, int[] nums) {
        int sum=0,l=0,mini=Integer.MAX_VALUE;
        for(int r=0;r<nums.length;r++){
            sum=sum+nums[r];
            while(sum>=t){
                mini=Math.min(mini,r-l+1);
                sum=sum-nums[l];
                l++;
            }
        }
        if(mini==Integer.MAX_VALUE){
            mini=0;
        }
        return mini;
    }
}