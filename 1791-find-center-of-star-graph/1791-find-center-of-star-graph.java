class Solution {
    public int findCenter(int[][] edges) {
        int m=edges.length;
        int n=edges[0].length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++){
                int k=edges[i][j];
                map.put(k,map.getOrDefault(k,0)+1);
            }
        }
        int res=-1;
        for(int key:map.keySet())
        {
         if(map.get(key)==m)
         res=key;
        }
        return res;
    }
}