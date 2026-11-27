class Solution {
    public boolean isPalindrome(String s) {
        char[] c=s.toCharArray();
        int l=0,r=c.length-1;
        int flag=0;
        while(l<r){
            if(Character.isLetterOrDigit(c[l]) && Character.isLetterOrDigit(c[r])){
                if(Character.toLowerCase(c[l])!=Character.toLowerCase(c[r])){
                    flag=1;
                }
                l++;
                r--;
            }
            else if(!Character.isLetterOrDigit(c[l])){
                l++;
            }
            else{
                r--;
            }
        }
        if(flag==0){
            return true;
        }
        else{
            return false;
        }
    }
}
