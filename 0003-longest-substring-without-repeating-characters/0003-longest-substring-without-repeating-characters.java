class Solution {
    public int lengthOfLongestSubstring(String s) {
        int k = 0;
        int max = 0;

        for(int i = 0;i<s.length();i++){
            for(int j = k;j<i;j++){
                if(s.charAt(i) == s.charAt(j)){
                    k = j + 1;
                    break;
                }
            }   
            max = Math.max(max,i - k+1);    
        }
        return max;
    }
}