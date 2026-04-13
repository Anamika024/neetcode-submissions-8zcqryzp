class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int s : stones) {
            pq.offer(-s);
        }
        while(pq.size()>1) {
            int x = pq.poll();
            int y = pq.poll();
            System.out.println(x + "," + y);
            if(x<y) {
                pq.offer(x-y);
            }
        }
        pq.add(0);
        return Math.abs(pq.peek());
        // return pq.isEmpty() ? 0 : pq.remove();

    }
}
