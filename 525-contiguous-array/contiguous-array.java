class Solution {
    public int findMaxLength(int[] nums) {

        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        int prefixsum = 0;
        int len = 0;
        map.put(0,-1); 
        for(int i = 0 ; i <n;i++){


            if(nums[i] == 0){
                prefixsum--;
            }else{
                prefixsum++;
            }

            if(map.containsKey(prefixsum)){
                len = Math.max(len,i-map.get(prefixsum));
            }else{
                map.put(prefixsum,i);
            }
        }

        return len;
        
    }
}