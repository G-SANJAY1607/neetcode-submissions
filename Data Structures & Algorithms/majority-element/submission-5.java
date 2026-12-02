class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int maxi=nums[0];
        for(int a:map.keySet()){
            if(map.get(a)>=nums.length/2 && map.get(a)>=map.get(maxi)){
                maxi=a;
            }
        }
        return maxi;
    }
}