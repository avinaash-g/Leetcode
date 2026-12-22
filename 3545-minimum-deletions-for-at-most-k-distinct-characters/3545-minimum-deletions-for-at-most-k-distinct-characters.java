class Solution 
{
    public int minDeletion(String s, int k) 
    {
        Map<Character,Integer> map=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        list.addAll(map.values());
        Collections.sort(list);

        int d=map.size()-k;
        if(d<=0)
        {
            return 0;
        }
        int sum=0;
        for(int i=0;i<d;i++)
        {
            sum+=list.get(i);
        }
        return sum;
    }
}