class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> arr = new HashSet<>();
        int i=0;
        int maxl=0;

        for(int j=0; j<s.length(); j++){
            while(arr.contains(s.charAt(j))){
                arr.remove(s.charAt(i));
                i++;
            }


            arr.add(s.charAt(j));
            maxl= Math.max(maxl, j-i+1);
             

        }
        return maxl;
        
    }
}