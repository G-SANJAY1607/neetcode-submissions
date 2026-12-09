class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> arr=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }

        for(int a:map.keySet()){
            if(map.get(a)>(nums.length/3)){
                arr.add(a);
            }
        }
        return arr;
    }
}