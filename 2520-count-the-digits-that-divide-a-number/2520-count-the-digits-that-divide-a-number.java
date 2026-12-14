class Solution 
{
    public int countDigits(int n) 
    {
        int count=0;
        int org=n;
        while(n>0)
        {
            int l=n%10;
            if(l!=0 && org%l==0)
            {
                count++;
            }
            n=n/10;
        }
        return count;
    }
}