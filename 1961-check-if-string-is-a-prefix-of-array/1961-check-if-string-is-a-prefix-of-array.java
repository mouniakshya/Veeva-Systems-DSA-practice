class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String st="";
        int n=words.length;
        int i=0;
        for(;i<words.length;i++){
            st=st+words[i];
            if(st.equals(s))
            break;

            if(!(st.equals(s)))
            {
                if(!s.contains(words[i]))
                return false;
            }
            
        }
        if(i==n &&!(st.equals(s)))
        return false;

        return true;
    }
}