class Solution {
    public int totalFruit(int[] fruits) {
        int low = 0, maxLength = 0;
        int n = fruits.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int high = 0; high < n; high++){
            int incoming =  fruits[high];
            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            while(map.size() > 2){
                int outgoing = fruits[low];
                map.put(outgoing, map.get(outgoing) - 1);
                
                if(map.get(outgoing) == 0){
                    map.remove(outgoing);
                }
                low++;
            }
            int length = high - low + 1;
            maxLength = Math.max(maxLength, length);
        }
        return maxLength;
    }
}