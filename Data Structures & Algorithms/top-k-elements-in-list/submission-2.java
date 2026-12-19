class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap();
        for(int n : nums) {
            frequencyMap.put(n, frequencyMap.getOrDefault(n, 0) + 1);
        }

        List<Integer> list = new ArrayList(frequencyMap.keySet());
        list.sort((a,b) -> frequencyMap.get(b) - frequencyMap.get(a));

        int[] res = new int[k];
        for(int i = 0 ; i < k ; i++) {
            res[i] = list.get(i);
        }
        return res;
    }
}
