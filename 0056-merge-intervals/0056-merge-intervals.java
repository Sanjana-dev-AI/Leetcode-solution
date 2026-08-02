class Solution {
    public int[][] merge(int[][] intervals) {
        // sort 2D array
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        //  store the result;
        List<int[]>ans=new ArrayList<>();
        // let first internal is curr
        int start=intervals[0][0];
        int end=intervals[0][1];
        // move the  remains intervals
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=end){
                end=Math.max(end,intervals[i][1]);
            }
            else{
                ans.add(new int[]{start,end});
                start=intervals[i][0];
                end=intervals[i][1];
            }
        }
        ans.add(new int[]{start,end});
        return ans.toArray(new int[ans.size()][]);
        
    }
}