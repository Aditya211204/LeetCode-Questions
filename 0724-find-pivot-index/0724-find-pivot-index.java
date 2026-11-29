class Solution {
    public int pivotIndex(int[] nums) {

        int[] arr = new int[nums.length];
        int sum =0;

        for(int i=0; i<nums.length; i++){
            sum= nums[i]+sum;
            arr[i]=sum;
        }

        for(int j=0; j<nums.length; j++){

            int left =0;
            int right =0;

            if(j>0){
                left = arr[j-1];
            }

            if(j<nums.length){
                right=sum-arr[j];
            }

            if(left==right){
                return j;
            }
        }
        return -1;
        
    }
}