class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int noDeletion = arr[0];
        int oneAllowed = arr[0];
        int best = arr[0];

        for(int i= 1; i< n; i++){
            int x = arr[i];
            oneAllowed = Math.max(x, Math.max(oneAllowed + x, noDeletion));
            noDeletion = Math.max(x, noDeletion+x);

            best = Math.max(best, oneAllowed);
        }
        return best;
    }
}