class Solution {
    public List<String> letterCombinations(String digits) {
       HashMap<Integer, String> map = new HashMap<>();
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");

       if(digits == null || digits.isEmpty()){
        return new ArrayList<>();
       }
      List<String> result = new ArrayList<>();
      backtrack(digits , 0 , new StringBuilder(),map,result);
      return result;
      
    }

    public void backtrack(String digits,int index,StringBuilder current,HashMap<Integer,String> map,List<String> result){
        if(index == digits.length()){
           result.add(current.toString());
           return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = map.get(digit);

        for(int i=0;i<letters.length();i++){
            current.append(letters.charAt(i));
            backtrack(digits , index + 1,current,map,result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}