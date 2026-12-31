class Solution 
{
    public int findCenter(int[][] e) 
    {
        int ans=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<e.length;i++)    
        {
            for(int j=0;j<e[i].length;j++)
            {
                map.put(e[i][j],map.getOrDefault(e[i][j],0)+1);
            }
        }

        for(int k:map.keySet())
        {
            if(map.get(k)==e.length)
            {
                return k;
            }
        }
        return -1;
    }
}