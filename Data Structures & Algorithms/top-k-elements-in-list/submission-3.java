class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        int[] result = new int[k];
        
        for (int n : nums)
            freqMap.put(n, freqMap.getOrDefault(n, 0) + 1);

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(freqMap.get(b), freqMap.get(a))
        );

        maxHeap.addAll(freqMap.keySet());
        
     
       for(int i=0; i<k ; i++){
           result[i] = maxHeap.poll();
       }
        
        return result;
    }
}
