class Solution 
{
    public int subtractProductAndSum(int num) 
    {
        int pro=1,sum=0;    
        while(num>0)
        {
            int ld=num%10;
            pro*=ld;
            sum+=ld;

            num=num/10;
        }

        int ans=pro-sum;
        return ans;
    }
}