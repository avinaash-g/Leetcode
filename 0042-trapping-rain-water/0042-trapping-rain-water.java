class Solution 
{
    public int trap(int[] height) 
    {
        int max=0;
        int l=0,r=height.length-1;
        int lmax=height[l],rmax=height[r];
        int total=0;
        while(l<=r)
        {
            if(height[l]<=height[r])
            {
                if(height[l]>=lmax)
                {
                    lmax=height[l];
                }
                else
                {
                    total+=lmax-height[l];
                }
                l++;
            }
            else
            {
                if(height[r]>=rmax)
                {
                    rmax=height[r];
                }
                else
                {
                    total+=rmax-height[r];
                }
                r--;
            }
        }
        return total;
    }
}