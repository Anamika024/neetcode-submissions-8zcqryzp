class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a, b) -> {
            return b.getValue()-a.getValue();
        });
        pq.addAll(map.entrySet());
        // while(!pq.isEmpty()) {
        //     Map.Entry<Integer, Integer> e = pq.poll();
        //     if (e != null) {
        //          System.out.println(e.getKey() + "->" + e.getValue());
        //     }
           
        // }

        int[] result = new int[k];
        int i = 0;
        while(i < k && !pq.isEmpty()) {
            Map.Entry<Integer, Integer> e = pq.poll();
            if (e != null) {
                result[i] = e.getKey();
                System.out.println(e.getKey() + "->" + e.getValue());
                i++;
            }
        }

        return result;
    }
}
