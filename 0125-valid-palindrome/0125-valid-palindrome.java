class Solution {
    public boolean isPalindrome(String s) {

        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]", "");
        char[] a = s.toCharArray();
        char[] b = new char[a.length];
        int j=0;

        for(int i = a.length-1; i>=0; i--){
            b[j]=a[i];
            j++;
        }
        return Arrays.equals(a,b);

    }
}