class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       int[] res = new int[k];

        Map<Integer, Integer> map = new HashMap<>();
       // use min heap instead of max heap
       PriorityQueue<Integer> q = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));

       for(int i : nums){
        map.put(i, map.getOrDefault(i, 0) + 1);
       }

       for(Map.Entry<Integer, Integer> e : map.entrySet()){
        q.offer(e.getKey());

        if(q.size() > k) q.poll();
       }

       for(int i = 0; i<k; i++){
        res[i] = q.poll();
       }
       return res;

    
    }
}
