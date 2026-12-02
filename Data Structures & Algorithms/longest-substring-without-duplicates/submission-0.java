class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,maxi=0;
        HashMap<Character,Integer> map=new HashMap<>();
        char[] ch=s.toCharArray();
        for(int r=0;r<ch.length;r++){
            map.put(ch[r],map.getOrDefault(ch[r],0)+1);
            while(map.get(ch[r])>1){
                map.put(ch[l],map.getOrDefault(ch[l],0)-1);
                l++;
            }
            maxi=Math.max(maxi,r-l+1);
        }
        return maxi;
    }
}
