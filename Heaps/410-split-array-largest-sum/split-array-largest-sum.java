
class Solution {
    public int splitArray(int[] a, int k) {
     int l=0,r=0,ans=0;
     for(int i:a){
         r+=i;
         l=Math.max(l,i);
     }
     while(l<=r){
        int mid=l+(r-l)/2,subarr=1,sum=0;
        for(int i:a){
            sum+=i;
            if(sum>mid){
                subarr++;
                sum=i;
                if(subarr>k) break;
            }
        }
        if(subarr>k){
            l=mid+1;
        }
        else{
            ans=mid;
            r=mid-1;
        }
     }
     return ans;
    }
}
