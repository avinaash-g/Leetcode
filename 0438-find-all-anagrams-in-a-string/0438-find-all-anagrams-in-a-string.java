class Solution 
{
    public List<Integer> findAnagrams(String s, String p) 
    {
        List<Integer> list=new ArrayList<>();
        if(p.length()>s.length())
        {
            return list;
        }

        Map<Character,Integer> map1=new HashMap<>();
        Map<Character,Integer> map2=new HashMap<>();

        for(int i=0;i<p.length();i++)
        {
            char ch=p.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<p.length();i++)
        {
            char ch=s.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }

        if(map1.equals(map2)){list.add(0);}

        int l=0;
        for(int r=p.length();r<s.length();r++)
        {
            char left=s.charAt(l);
            map2.put(left,map2.get(left)-1);

            if(map2.get(left)==0)
            {
                map2.remove(left);
            }

            char right=s.charAt(r);
            map2.put(right,map2.getOrDefault(right,0)+1);
            l++;

            if(map1.equals(map2))
            {
                list.add(l);
            }
        }
        return list;
    }
}