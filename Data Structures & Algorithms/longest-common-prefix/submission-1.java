class Solution {
    public String longestCommonPrefix(String[] str) {
        // LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
        // ArrayList<Character> arr=new ArrayList<>();
        // int a=strs.length;
        // for(String s: strs){
        //     char[] ch=s.toCharArray();
        //     for(char n:ch){
        //         map.put(n,map.getOrDefault(n,0)+1);
        //     }
        // } 
        // for(char c: map.keySet()){
        //     if(map.get(c)>=a){
        //         arr.add(c);
        //     }
        // }
        // String str="";
        // for(char c1:arr){
        //     str=str+c1;
        // }
        // return str;

        Arrays.sort(str);
        String s1=str[0];
        String s2=str[str.length-1];
        String s="";
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)==s2.charAt(i)){
                s=s+s1.charAt(i);
            }
            else{
                break;
            }
        }
        return s;
    }
}