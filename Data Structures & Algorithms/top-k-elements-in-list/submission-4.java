class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        ArrayList<Integer> arr=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int maxi,num;
        while(k>0){
            maxi=0;
            num=0;
            for(int a:map.keySet()){
                if(map.get(a)>=maxi){
                    maxi=map.get(a);
                    num=a;
                }
            }
            arr.add(num);
            map.remove(num);
            k--;
        }
        int[] ar=new int[arr.size()];
        for(int i=0;i<arr.size();i++){
            ar[i]=arr.get(i);
        }
        return ar;
    }
}
