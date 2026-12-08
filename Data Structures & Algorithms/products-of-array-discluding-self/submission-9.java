class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];

        int total = 1;
        int count = 0;

        for(int i = 0; i < n; i++) {

            if(nums[i] == 0) {
                count++;
            }
            else {
                total = total * nums[i];
            }
        }

        if(count > 1) {
            return ans;
        }

        for(int i = 0; i < n; i++) {

            if(count == 1) {

                if(nums[i] == 0) {
                    ans[i] = total;
                }
                else {
                    ans[i] = 0;
                }

            }
            else {
                ans[i] = total / nums[i];
            }
        }

        return ans;
    }
}
