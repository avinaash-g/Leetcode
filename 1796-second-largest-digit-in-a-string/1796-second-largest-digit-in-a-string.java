class Solution 
{
    public int secondHighest(String s1) 
    {
        int f=-1,s=-1;
        for(int i=0;i<s1.length();i++)
        {
            char ch=s1.charAt(i);
            if(Character.isDigit(ch))
            {
                int num=ch-'0';
                if(num>f)
                {
                    s=f;
                    f=num;
                }
                else if(num>s && num<f)
                {
                    s=num;
                }
            }
        
        
        }
        return s;
    }
}