class Solution {
    public int trailingZeroes(int n) {

        int count = 0;
        int i = n;

        while(i / 5 != 0){
            count = count + i / 5;
            i = i / 5;
        }

        return count;
    }
}