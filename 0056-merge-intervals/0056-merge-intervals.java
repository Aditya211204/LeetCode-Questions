class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals,(a,b)->
            Integer.compare(a[0],b[0]));

        int[][] answer = new int[intervals.length][2];  

        int start = intervals[0][0];
        int end = intervals[0][1];
        int count=0;

        for(int i=1; i<intervals.length; i++){
            if(intervals[i][0]>end){

                answer[count][0]=start;
                answer[count][1]=end;
                count++;    

                start=intervals[i][0];
                end=intervals[i][1];
            }
            else{
                end=Math.max(intervals[i][1],end);
            }
        }
        answer[count][0]=start;
        answer[count][1]=end;
        count++;

        return Arrays.copyOf(answer, count);

    }
}