class Solution {
    public String longestCommonPrefix(String[] strs) {
        String str = strs[0];
        int i = str.length();
        for(String s:strs){
            while(i>0 && !s.startsWith(str.substring(0,i))){
                i--;
            }
        }
        return str.substring(0,i);
    }
}