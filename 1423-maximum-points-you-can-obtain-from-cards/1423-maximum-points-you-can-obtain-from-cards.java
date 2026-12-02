class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int frontsum=0;
        int backsum=0;
        int j= cardPoints.length-1;
        for(int i=0; i<k; i++){
            frontsum+=cardPoints[i];

        }
        int sum=frontsum;
        for(int i=k-1; i>=0; i--){
            frontsum-=cardPoints[i];
            backsum+=cardPoints[j];
            j--;
            sum=Math.max(sum,(frontsum+backsum));

        }
        return sum;
    }
}