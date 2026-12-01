class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0,c=0,maxi=0;
        for(int r=0;r<nums.length;r++){
            if(nums[r]==0){
                c++;
            }
            while(c>k){
                if(nums[l]==0){
                    c--;
                }
                l++;
            }
            maxi=Math.max(maxi,r-l+1);
        }
        return maxi;
    }
}