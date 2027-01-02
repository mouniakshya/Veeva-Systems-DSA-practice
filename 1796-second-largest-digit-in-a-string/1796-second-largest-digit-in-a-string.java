class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int smax=-1;
      for(int i=0;i<s.length();i++)
      {
        char c=s.charAt(i);
      if(Character.isDigit(c))
      {
        int a=c-'0';
        if(a>max)
        {
            
            smax=max;
            max=a;
        }
        else if(a>smax && max>a)
        smax=a;

      }
      }

    return smax;
    }
}