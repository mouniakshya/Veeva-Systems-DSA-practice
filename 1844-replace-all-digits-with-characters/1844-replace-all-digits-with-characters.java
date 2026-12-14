class Solution {
    public String replaceDigits(String s) {
        String st="";
        int n=s.length();
        for(int i=0;i<n;i++)
        {

            char c=s.charAt(i);
            if(!Character.isDigit(c))
            st=st+c;
            else
            {
                char c1=s.charAt(i-1);
                char c2 = (char) (c1 + c - '0');

                st=st+c2;
            }

        }
        return st;
    }
}