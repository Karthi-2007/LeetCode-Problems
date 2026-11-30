class Solution {
    public int findLHS(int[] nums) {
        HashMap<Integer,Integer> fre = new HashMap<>();
        int maxlen = 0;
        for(int num : nums){
            int count = fre.getOrDefault(num,0)+1;
            fre.put(num,count);

            if(fre.containsKey(num+1)){
                maxlen = Math.max(maxlen,count+fre.get(num+1));
            }

            if(fre.containsKey(num-1)){
                maxlen = Math.max(maxlen,count+fre.get(num-1));
            }
        }
        return maxlen;
    }
}