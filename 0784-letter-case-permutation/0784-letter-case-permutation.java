class Solution {
    public List<String> letterCasePermutation(String s) {
        return helper(s,0,new StringBuilder(),new ArrayList<>());
    }

    public List<String> helper(String s,int index,StringBuilder sb,List<String> sl){
        if(s.length() == sb.length()){
            sl.add(sb.toString());
            return sl;
        }

        char c = s.charAt(index);

        if(Character.isLetter(c)){
            sb.append(Character.toLowerCase(c));
            helper(s,index+1,sb,sl);
            sb.deleteCharAt(sb.length()-1);

            sb.append(Character.toUpperCase(c));
            helper(s,index+1,sb,sl);
            sb.deleteCharAt(sb.length()-1);

        }else{
            sb.append(c);
            helper(s,index+1,sb,sl);
            sb.deleteCharAt(sb.length()-1);
        }

        return sl;
    }
}