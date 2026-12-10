class Solution {
    public int majorityElement(int[] nums) {
      int el = 0;
      int cnt = 0;
      for(int num : nums){
        if(cnt == 0){
            el = num;
        }

        if(num == el){
            cnt++;
        }else{
            cnt--;
        }

      }
      return el;
    }
}