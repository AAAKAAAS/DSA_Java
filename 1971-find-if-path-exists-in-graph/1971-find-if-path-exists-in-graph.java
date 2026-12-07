class Solution {
    public boolean validPath(int N, int[][] edges, int s, int d) {
        List<List<Integer>> abc = new ArrayList<>();
        for(int i=0;i<N;i++)abc.add(new ArrayList<>());
        int n=edges.length;
        for(int i=0;i<n;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            abc.get(a).add(b);
            abc.get(b).add(a);
        }
        Queue<Integer> q = new LinkedList<>();
        boolean visit[]=new boolean[N];
        if(s==d)return true;
        q.offer(s);
        visit[s]=true;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int adj:abc.get(node)){
                if(!visit[adj]){
                    visit[adj]=true;
                    q.offer(adj);
                    if(adj==d)return true;
                }
            }
        }
        return false;
    }
}