class Solution {
    public int singleNumber(int[] nums) {

        Arrays.sort(nums);
        int num;
        int i=0;
        int j =i+1;

        for(i=0; i<nums.length-1; i+=2){
            
            if(nums[i]==nums[j]){
                j+=2;
            }
            else{
                return nums[i];
            }
        }
        return nums[nums.length-1];
    }
}