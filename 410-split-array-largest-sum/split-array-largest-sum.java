class Solution {
    public int splitArray(int[] nums, int k) {
        int left=0;
        int right=0;
        for(int n:nums)
        {
            left=Math.max(left,n);
            right+=n;
        }
        int ans=right;
        while(left<=right)
        {
           int mid=(left+right)/2;
           int currentsum=0;
           int subarrays=1;
           for(int n:nums)
           {
             if(currentsum+n>mid)
             {
                subarrays++;
                currentsum=n;
             }
             else
             {
                currentsum+=n;
             }
           }
           if(subarrays<=k)
           {
             ans=mid;
             right=mid-1;
           }
           else
           {
            left=mid+1;
           }

        }
        return ans;
        
    }
}