class Solution {
    // public int f(int[] nums,int k){
    //     int l=0,sum=0,c=0;
    //     if (k < 0) {
    //         return 0;
    //     }
    //     for(int r=0;r<nums.length;r++){
    //         sum=sum+nums[r];
    //         while(sum>k){
    //             sum=sum-nums[l];
    //             l++;
    //         }
    //         c+=(r-l+1);
    //     }
    //     return c;
    // }
    // public int subarraySum(int[] nums, int k) {
    //     int f1=f(nums,k);
    //     int f2=f(nums,k-1);
    //     return f1-f2;
    // }

    public int subarraySum(int[] nums, int k){
        int c=0;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum=sum+nums[j];
                if(sum==k){
                    c++;
                }
            }
        }
        return c;
    }
}