class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int maxSum = Integer.MIN_VALUE;
        int sum=0;
        for(int i=0; i<nums.length -k+1 ; i++){
            int start = i;

            for(int j=start; j<start+k; j++){
                sum=sum+nums[j];
            }
            maxSum= Math.max(sum, maxSum);
            
            sum=0;

        }
        
        return(double) maxSum/k;
    }
}