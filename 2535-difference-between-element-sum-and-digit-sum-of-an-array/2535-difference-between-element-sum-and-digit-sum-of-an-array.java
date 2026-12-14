class Solution 
{
    public int differenceOfSum(int[] nums) 
    {
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
        }    

        int dsum=0;
        for(int i=0;i<nums.length;i++)
        {
            int n=nums[i];
            while(n>0)
            {
                int dig=n%10;
                dsum+=dig;
                n=n/10;
            }
        }

        return Math.abs(sum-dsum);
    }
}