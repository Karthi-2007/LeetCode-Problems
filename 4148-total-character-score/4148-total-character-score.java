class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] limitMap = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            limitMap[chars.charAt(i) - 'a'] = limits[i];
        }

        int[] freq = new int[26];
        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        int score = 0;
        for (int c = 0; c < 26; c++) {
            score += Math.min(freq[c], limitMap[c]);
        }

        return score;
    }
}