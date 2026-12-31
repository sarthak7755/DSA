class Solution {
    public int findCenter(int[][] edges) {
        int[] count =new int[edges.length+2];
        List<List<Integer>> l=new ArrayList<>();
        boolean[] v=new boolean[edges.length+2];
        for(int i=0;i<=edges.length+2;i++){
            l.add(new ArrayList<>());
        }
        for(int[] i:edges){
            int x=i[0];
            int y=i[1];
            l.get(x).add(y);
            l.get(y).add(x);
        }
        bfs(1,l,count,v);
        for(int i=1;i<=count.length;i++){
            if(count[i]!=1){
                return i;
            }
        }
        return 0;
    }
    void bfs(int s,List<List<Integer>> l,int[] count,boolean[] v){
        Queue<Integer> q=new LinkedList<>();
        q.add(s);
        v[s]=true;
        while(!q.isEmpty()){
            int x=q.poll();
            for(int i:l.get(x)){
                if(!v[i]){
                    v[i]=true;
                    count[x]++;
                    q.add(i);
                }
                else{
                    count[x]++;
                }
            }
        }
    }
}