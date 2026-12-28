class Solution 
{
    public int minLights(int[] lights) 
    {
        int n=lights.length;
        boolean [] bool=new boolean[n];int c=0;int ans=0;
        int [] dif=new int[n+1];
        for(int i=0;i<n;i++)
        {
            if(lights[i]>0)
            {
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);

                dif[l]++;
                dif[r+1]--;
            }
        }

        for(int i=0;i<n;i++)
        {
            c+=dif[i];
            if(c>0)
            {
                bool[i]=true;
            }
        }

        for(int i=0;i<n;i++)
        {
            if(!bool[i])
            {
                ans++;

                int right=Math.min(n-1,i+2);

                for(int j=i;j<=right;j++)
                {
                    bool[j]=true;
                }
            }
        }
        return ans;
    }
}