class Solution {
    public int minDays(int[] nums, int m, int k) {
    if((long) m*k>nums.length) return -1;
     int l=1,r=-1,ans=0;
     for(int i:nums) r= Math.max(r,i);
     while(l<=r){
        int mid= l+(r-l)/2;
        int c=0,cons=0;
        for(int i=0;i<nums.length;i++){
            if(mid>=nums[i]){
                cons+=1;
                if(cons==k){
                    c++;
                    cons=0;
                }
            }
            else cons=0;        
        }
        
        if(c>=m){
            ans=mid;
            r=mid-1;
        }
        else l=mid+1;
     }
     return ans;
    }
}