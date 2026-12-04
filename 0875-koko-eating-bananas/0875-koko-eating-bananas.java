class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int i = 1;
        int j = 0;

        for(int x = 0; x < piles.length; x++){
            j = Math.max(j, piles[x]);
        }

        int ans = j;

        while(i <= j){

            int mid = i + (j - i) / 2;
            long hours = 0;

            for(int x = 0; x < piles.length; x++){

                hours = hours + piles[x] / mid;

                if(piles[x] % mid != 0){
                    hours++;
                }
            }

            if(hours <= h){
                ans = mid;
                j = mid - 1;
            }
            else{
                i = mid + 1;
            }
        }

        return ans;
    }
}