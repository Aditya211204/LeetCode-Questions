class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)->
            Integer.compare(a[0],b[0]));

        int count=1;
        
        int start=points[0][0];
        int end=points[0][1];

        for(int i=1; i<points.length; i++){
            if(points[i][0]>end){
                start=points[i][0];
                end=points[i][1];
                count++;
            }
            else{
                start=Math.min(points[i][0], start);
                end=Math.min(points[i][1], end);
            }
        }
        return count;
    }
}