class Solution 
{
    public int[] productExceptSelf(int[] nums) 
    {
        int [] arr=new int[nums.length];
        int lsum=1;
        for(int i=0;i<nums.length;i++)
        {
            arr[i]=lsum;
            lsum*=nums[i];
        }
        int rsum=1;
        for(int i=nums.length-1;i>=0;i--)
        {
            arr[i]*=rsum;
            rsum*=nums[i];
        }
        return arr;
    }
}