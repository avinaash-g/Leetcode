class Solution 
{
    public int bulbSwitch(int n) 
    {
        // String ans[]=new String[n];
        // Arrays.fill(ans,"off");

        // for(int i=0;i<n;i++)
        // {
        //     if(i==0)
        //     {
        //         Arrays.fill(ans,"on");
        //     }
        //     else
        //     {
        //         for(int j=i;j<n;j+=i+1)
        //         {
        //             if(ans[j].equals("on"))
        //             {
        //                 ans[j]="off";
        //             }
        //             else
        //             {
        //                 ans[j]="on";
        //             }
        //         }
        //     }
        // }

        // int c=0;
        // for(int i=0;i<ans.length;i++)
        // {
        //     if(ans[i].equals("on"))
        //     {
        //         c++;
        //     }
        // }

        // return c;

        return (int)Math.sqrt(n);
    }
}