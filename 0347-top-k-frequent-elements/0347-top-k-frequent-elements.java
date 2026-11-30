class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.merge(nums[i],1,Integer :: sum);
        }
        PriorityQueue<int []> pq = new PriorityQueue<>((a,b) -> b[1] != a[1] ? b[1] - a[1] : b[0] - a[0]);

        for(int a : m.keySet()){
            int[] arr = new int[2];
            arr[0] = a;
            arr[1] = m.get(a);
            pq.offer(arr);
        }

        int[] res = new int[k];
        int i = 0;
        while(k-->0 && !pq.isEmpty()){
            res[i] = pq.poll()[0];
            i++;
        }

        return res;
    }
}