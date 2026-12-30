class Solution {
    class pair implements Comparable<pair>{
    int ele;
    int fre;
    pair(int ele,int fre){
        this.ele=ele;
        this.fre=fre;
    }
    public int compareTo(pair p){
        if(this.fre==p.fre) return this.ele-p.ele;
        return this.fre-p.fre;
    }

}
    public int[] topKFrequent(int[] arr, int k) {
         HashMap<Integer,Integer>map= new HashMap<>();
        for(int ele: arr){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        PriorityQueue<pair>pq= new PriorityQueue<>();
        for(int ele: map.keySet()){
            int fre=map.get(ele);
            pq.add(new pair(ele,fre));
            if(pq.size()>k)pq.remove();
        }
       ArrayList<Integer> ans = new ArrayList<>();

while(pq.size() > 0){
    pair top = pq.remove();
    ans.add(top.ele);
}

Collections.reverse(ans);

int[] res = new int[ans.size()];

for(int i = 0; i < ans.size(); i++){
    res[i] = ans.get(i);
}

return res;
    }
}