class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
       TreeSet<Long> t = new TreeSet<>();
       for(int i=0;i<nums.length;i++){

         long curr = nums[i];

         Long ceil = t.ceiling(curr - valueDiff);

         if(ceil != null && ceil <= curr + valueDiff){
                 return true;
         }

         t.add(curr);

         if(i >= indexDiff){
            t.remove((long) nums[i - indexDiff]);
         }
       }
       return  false;
    }
}