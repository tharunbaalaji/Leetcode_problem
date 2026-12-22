class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int low=1;
        int high=position[position.length-1]-position[0];
        int ans=high;
        while(low<=high)
        {
            int mid=(low+high)/2;
            if(canPlace(position,m,mid))
            {
                ans=mid;
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        return ans;
    }
        public boolean canPlace(int[]position,int m,int mindist)
        {
            int balls=1;
            int pos=position[0];
            for(int i=1;i<position.length;i++)
            {
                if(position[i]-pos>=mindist)
                {
                    balls++;
                    pos=position[i];
                    if(balls==m)
                    {
                        return true;
                    }
                }
            }
            return false;
        }
        
    }
