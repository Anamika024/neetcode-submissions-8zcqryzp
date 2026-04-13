class Solution {
    public int lastStoneWeight(int[] stones) {
       PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) {
            pq.offer(s);
        }
        while (pq.size() > 1) {
            int x = pq.poll();
            int y = pq.poll();
            System.out.println(x + "," + y);
            if (x > y) {
                pq.offer(x - y);
            }
        }
        pq.offer(0);
        return pq.peek();
        // return pq.isEmpty() ? 0 : pq.remove();

    }
}
