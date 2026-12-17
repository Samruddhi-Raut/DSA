class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> ans = new ArrayList<>();

        int n = intervals.length;
        int i = 0;

        int start1 = newInterval[0];
        int end1 = newInterval[1];
        // Case 1: Before newInterval
        while(i < n){
            int start2 = intervals[i][0];
            int end2 = intervals[i][1];

            if(end2 >= start1){
                break;
            }

            ans.add(new int[]{start2, end2});
            i++;
        }

        // Case 2: Overlapping intervals
        while(i < n){
            int start2 = intervals[i][0];
            int end2 = intervals[i][1];

            if(start2 > end1){
                break;
            }

            start1 = Math.min(start1, start2);
            end1 = Math.max(end1, end2);
            i++;
        }

        ans.add(new int[]{start1, end1});

        // Case 3: Remaining intervals
        while(i < n){
            ans.add(intervals[i]);
            i++;
        }

        return ans.toArray(new int[ans.size()][]);
    }
}