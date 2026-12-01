class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        int c=0,sum=0,avg,l=0;
        for(int i=0;i<k;i++){
            sum=sum+arr[i];
        }
        avg=sum/k;
        if(avg>=t){
            c++;
        }
        for(int r=k;r<arr.length;r++){
            sum=sum+arr[r];
            sum=sum-arr[l];
            avg=sum/k;
            if(avg>=t){
                c++;
            }
            l++;
        }
    return c;
    }
}