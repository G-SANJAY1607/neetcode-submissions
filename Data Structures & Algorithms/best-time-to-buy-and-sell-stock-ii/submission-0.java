class Solution {
    public int maxProfit(int[] arr) {
        int l=0,r=1,sum=0;
        while(r<arr.length){
            if(arr[r]-arr[l]>0){
                sum=sum+(arr[r]-arr[l]);
            }
            l++;
            r++;
        }
        return sum;
    }
}