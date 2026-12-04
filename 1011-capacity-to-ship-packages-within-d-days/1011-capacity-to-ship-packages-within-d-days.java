class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int mins=0;
        int maxs=0;
        

        for(int i =0; i<weights.length; i++){
            mins=Math.max(mins, weights[i]);
            maxs+=weights[i];
        }

        int ans=maxs;

        while(mins<=maxs){
            int mid=(maxs+mins)/2;

            int currentdays=1;
            int load=0;

            for(int i=0; i<weights.length; i++){
                
                if(load+weights[i]>mid){
                    currentdays++;
                    load=0;
                } 
                else{
                    
                }
                load+=weights[i];   
                    

            }

            if(currentdays<=days){
                ans=mid;
                maxs=mid-1;
            }
            else{
                mins=mid+1;
            }
        
        }
        return ans;

    }
}