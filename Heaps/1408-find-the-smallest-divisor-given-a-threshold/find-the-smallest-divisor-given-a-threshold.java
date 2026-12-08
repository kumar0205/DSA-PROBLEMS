class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int l=1,r=-1,ans=Integer.MAX_VALUE;
       for(int i:nums) r=Math.max(r,i);
       while(l<=r){
        int mid=l+(r-l)/2;
        int sum=0;
        for(int i:nums){
            sum += (i + mid - 1) / mid; //ceil of a number 7/3=3 
        }
        if(sum<=threshold){
            ans=mid;
            r=mid-1;
        }
        else {
            l=mid+1;
        }
       }
       return ans;
    }
}