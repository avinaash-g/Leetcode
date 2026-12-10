class Solution 
{
    public String minWindow(String s, String t) 
    {
        if(s.length()<t.length())    
        {
            return "";
        }
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<t.length();i++)
        {
            char ch=t.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        int l=0;
        int missing=t.length(),bestLength=Integer.MAX_VALUE;
        int start=0;

        for(int r=0;r<s.length();r++)
        {
            char ch=s.charAt(r);
            if(map.getOrDefault(ch,0)>0)
            {
                missing--;
            }
            map.put(ch,map.getOrDefault(ch,0)-1);
            while(missing==0)
            {
                int len=r-l+1;
                if(len<bestLength)
                {
                    bestLength=len;
                    start=l;
                }
                char lchar=s.charAt(l);
                map.put(lchar,map.getOrDefault(lchar,0)+1);
                if(map.get(lchar)>0)
                {
                    missing++;
                }
                l++;
            }
        }
        if(bestLength==Integer.MAX_VALUE)
        {
            return "";
        }
        return s.substring(start, start + bestLength);
    }
}