class Solution {
    public int longestCycle(int[] edges) {
        int n=edges.length;
        int [] visitedby=new int[n];
         Arrays.fill(visitedby, -1);

        int best = -1;
        for(int s=0;s<n;s++){
            if(visitedby[s]!=-1){
                continue;
            }int u=s;
            while(u!=-1 && visitedby[u]==-1){
                visitedby[u]=s;
                u=edges[u];

            }
            if(u!=-1 && visitedby[u]==s){
                int count=0;
                int v=u;
                do{
                    count++;
                    v=edges[v];
                }while(v!=u);
                best=Math.max(best,count);
            }
        }return best;
    }
}