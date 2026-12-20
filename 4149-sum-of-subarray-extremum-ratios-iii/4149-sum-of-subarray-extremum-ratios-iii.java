class Solution {
    public long extremumRatioSum(int[] nums) {
        int[] merodavine = nums;
        long total = 0;
        long run = 0;

        for (int i = 0; i < merodavine.length; i++) {
            if (i > 0 && merodavine[i] == merodavine[i - 1]) {
                run++;
            } else {
                run = 1;
            }
            total += run;
        }

        return total;
    }
}