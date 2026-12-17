class Solution
{
    public boolean judgeCircle(String s) 
    {
        int x=0,y=0,origin=0;
        for(int i=0;i<s.length();i++)    
        {
            char ch=s.charAt(i);
            if(ch=='R')
            {
                x++;
            }
            else if(ch=='L')
            {
                x--;
            }
            else if(ch=='U')
            {
                y++;
            }
            else 
            {
                y--;
            }
        }
        if(x==0 && y==0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}