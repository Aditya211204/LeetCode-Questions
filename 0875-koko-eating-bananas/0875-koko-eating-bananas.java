class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int mins=1;
        int maxs=0;
        int ans=0;

        for(int i =0; i<piles.length; i++){
            maxs=Math.max(maxs, piles[i]);
        }
        int currentspeed =0;

        while(mins<=maxs){
            int mid = (mins+maxs)/2;
            long Totalhours =0;

            for(int i=0; i<piles.length; i++){

                Totalhours += piles[i]/ mid;

                if(piles[i] % mid !=0){
                    Totalhours++;
                    
                }
            }
            if(Totalhours<=h){
                maxs=mid-1;
                ans=mid;

            }
            else{
                mins=mid+1;
            }
        }
        return ans;
    }
}