class Solution 
{
    public int[] topKFrequent(int[] nums, int k) 
    {
        int n=nums.length;
        int [] arr=new int[k];
   
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            if(map.containsKey(nums[i]))
            {
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            }
            else
            {
                map.put(nums[i],1);
            }
        }
        List<Map.Entry<Integer,Integer>> list=new ArrayList<>(map.entrySet());
        list.sort((a,b)->b.getValue()-a.getValue());
        for(int i=0;i<k;i++)
        {
            arr[i]=list.get(i).getKey();
        }
        return arr;
    }
}