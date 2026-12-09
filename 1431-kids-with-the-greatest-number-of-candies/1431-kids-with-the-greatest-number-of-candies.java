class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = candies[0];
        for(int num : candies){
            if(num > max){
                max = num;
            }
        }

        List<Boolean> result = new LinkedList<>();
        
        for(int num : candies){
            if(num + extraCandies >= max){
                result.add(true);
            }else{
                result.add(false);
            }
        }

        return result;
    }
}