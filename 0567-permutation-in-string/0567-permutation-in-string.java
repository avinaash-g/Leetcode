class Solution 
{
    public boolean checkInclusion(String s1, String s2) 
    {
        if(s1.length()>s2.length()){return false;}
        Map<Character,Integer> map1=new HashMap<>();
        Map<Character,Integer> map2=new HashMap<>();
        for(int i=0;i<s1.length();i++)
        {
            char ch=s1.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }    

        for(int i=0;i<s1.length();i++)
        {
            char ch=s2.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }

        if(map1.equals(map2))
        {
            return true;
        }
        
        int l=0;
        for(int r=s1.length();r<s2.length();r++)
        {
            char left=s2.charAt(l);
            map2.put(left,map2.get(left)-1);

            if(map2.get(left)==0){map2.remove(left);}
            
            char right = s2.charAt(r);
            map2.put(right, map2.getOrDefault(right, 0) + 1);

            l++;

            if(map1.equals(map2))
            {
                return true;
            }
        }
        return false;
    }
}