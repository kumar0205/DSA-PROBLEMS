class Solution {
    public double findMedianSortedArrays(int[] arr1, int[] arr2) {
      int n1=arr1.length,n2=arr2.length;
     int midval=(n1+n2)/2;
     double midval1=0,midval2=0;
     if((n1+n2)%2==0){
        midval1=helper(arr1,arr2,midval);
        midval2=helper(arr1,arr2,midval+1);
        return (midval1+midval2)/2;
     }
     else {
        midval1=helper(arr1,arr2,midval+1);
        return midval1;
     }
    }
    public double helper(int[] a, int[] b, int k){
      int l = Integer.MAX_VALUE, r = Integer.MIN_VALUE,ans=0;
      if (a.length > 0) { l = Math.min(l, a[0]); r = Math.max(r, a[a.length - 1]); }
      if (b.length > 0) { l = Math.min(l, b[0]); r = Math.max(r, b[b.length - 1]); }
      while(l<=r){
        int mid=l+(r-l)/2;
        int c = countLessOrEqual(a,mid)+countLessOrEqual(b,mid);
        if(c>=k){
            ans=mid;
            r=mid-1;
        }
        else l=mid+1;
      }
      return ans;
    }
    private int countLessOrEqual(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }
}