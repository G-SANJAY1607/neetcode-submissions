class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int maxi=0,ans=0;

        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }

        for(int a:map.keySet()){
            if(map.get(a)>maxi){
                maxi=map.get(a);
                ans=a;
            }
        }
        return ans;
    }
}