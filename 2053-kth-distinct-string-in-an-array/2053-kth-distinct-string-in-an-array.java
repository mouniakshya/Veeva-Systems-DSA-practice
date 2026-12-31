class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer>map=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
         String s=arr[i];
         map.put(s,map.getOrDefault(s,0)+1);
        }
        int kt=1;
        String st="";
        for(String key:map.keySet()){
        if(map.get(key)==1)
        {
            if(kt==k)
            return key;

            kt++;

        }
        }
        return st;
    }
}