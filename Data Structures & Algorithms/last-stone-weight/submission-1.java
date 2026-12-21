class Solution {
    public int lastStoneWeight(int[] stones) {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    for(int i=0; i<stones.length ; i++){
        maxHeap.offer(stones[i]);
    }
    while(maxHeap.size() > 1){
        int n1 = maxHeap.poll();
        int n2 = maxHeap.poll();
        if( n1 != n2)
            maxHeap.offer(Math.abs(n1-n2));
    }
    if(maxHeap.size() > 0) return maxHeap.poll();
    else return 0;
    }
}
