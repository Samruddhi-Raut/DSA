class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if((long) m*k > bloomDay.length){
            return -1;
        } 

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for(int day : bloomDay){
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        while(low <= high){
            int mid = low + (high - low)/2;
            if(isPossible(bloomDay, m, k, mid)){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }

    public boolean isPossible(int[] bloomDay, int m, int k, int day){
        int count = 0;
        int bouquet = 0;

        for(int i=0; i<bloomDay.length; i++){
            if(bloomDay[i] <= day){
                count++;

                if(count == k){
                    bouquet++;
                    count = 0;
                }
            }else{
                count = 0;
            }
        }
        return bouquet >= m;
    }
}