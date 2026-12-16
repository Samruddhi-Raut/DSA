class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0, maxLength = 0;
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int high = 0; high < n; high++){
            char incoming = s.charAt(high);
            map.put(incoming, map.getOrDefault(incoming, 0) + 1);
            
            while(high - low + 1 - maxFrequency(map) > k){
                char outgoing = s.charAt(low);
                map.put(outgoing, map.get(outgoing)-1);

                if(map.get(outgoing) == 0){
                    map.remove(outgoing);
                }
                low++;
            }
            maxLength = Math.max(maxLength, high-low+1);
        }
        return maxLength;
    }

    private int maxFrequency(HashMap<Character, Integer> map){
        int highest = 0;
        for(int count : map.values()){
            highest = Math.max(highest, count);
        }
        return highest;
    }
}