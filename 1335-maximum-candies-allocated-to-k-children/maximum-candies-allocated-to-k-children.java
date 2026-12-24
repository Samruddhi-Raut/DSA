class Solution {
    public int maximumCandies(int[] candies, long k) {
        int low = 1;
        int high = 0;
        int ans = 0;
        for(int candy : candies){
            high = Math.max(high, candy);
        }
        while(low <= high){
            int mid = low + (high - low)/2;

            if(isPossible(candies, k , mid)){
                ans = mid;
                low = mid+1;
            }else{
                high = mid - 1;
            }
        }
        
        return ans;
    }

    public boolean isPossible(int[] candies, long k, int mid){
        long children = 0;
        
        for(int candy : candies){
            children += candy / mid;
        }

        return children >= k;
    }
}