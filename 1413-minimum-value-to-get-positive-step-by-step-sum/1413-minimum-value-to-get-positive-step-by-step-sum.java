class Solution {
    public int minStartValue(int[] nums) {
        int prefixsum = 0;
        int minprefixsum = 0;
        for(int num : nums){
            prefixsum += num;
            minprefixsum = Math.min(prefixsum,minprefixsum);
        }
        return Math.max(1,1-minprefixsum);
    }
}