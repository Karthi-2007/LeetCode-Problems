class Solution {
    public int compareVersion(String version1, String version2) {
        String[] st1 = version1.split("\\.");
        String[] st2 = version2.split("\\.");

        int n = st1.length;
        int m = st2.length;
        int len = Math.max(n,m);

        for(int i=0;i<len;i++){
            int num1 = (i < n) ? Integer.parseInt(st1[i]) : 0;
            int num2 = (i < m) ? Integer.parseInt(st2[i]) : 0;

            if(num1 > num2) return 1;
            if(num1 < num2) return -1;
        }

        return 0;
    }
}