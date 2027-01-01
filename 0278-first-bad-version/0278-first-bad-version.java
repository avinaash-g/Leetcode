/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl 
{
    public int firstBadVersion(int n) 
    {
        // int ans=0;
        // for(int i=0;i<n;i++)
        // {
        //     if(isBadVersion(i))
        //     {
        //         return i;
        //     }
        // }

        int l=1,r=n;
        while(l<r)
        {
            int m=l+(r-l)/2;

            if(isBadVersion(m))
            {
                r=m;
            }
            else
            {
                l=m+1;
            }
        }
        return l;
    }
}