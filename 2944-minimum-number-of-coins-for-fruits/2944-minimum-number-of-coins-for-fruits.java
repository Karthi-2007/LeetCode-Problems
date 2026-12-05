class Solution {
    public int minimumCoins(int[] prices) {


        int n = prices.length;

        int dp [] = new int [n+2];

        Arrays.fill(dp,Integer.MAX_VALUE);

        for(int i =n;i>=1;i--){
            if(i*2 >= n){
                dp[i] = prices[i-1];
            }
            else{
                int k = Integer.MAX_VALUE;
                for(int j = 1;j<=2*i+1;j++){
                    k = Math.min(k, dp[j]);
                }
                dp[i] = prices[i-1] + k;
            }
            
        }
        return dp[1];
        
    }
}