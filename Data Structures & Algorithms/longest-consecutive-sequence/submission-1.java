class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int curr=0,c=0,maxi=0;
        for(int n:nums){
            set.add(n);
        }

        for(int a:set){
            if(!set.contains(a-1)){
                curr=a;
                c=1;
                while(set.contains(curr+1)){
                    curr++;
                    c++;
                }
                maxi=Math.max(maxi,c);
            }
        }
        return maxi;
    }
}
