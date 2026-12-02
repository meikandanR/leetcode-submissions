class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Long> set = new HashSet<>();
        long large = 0;
        for(long n : nums){
            large = Math.max(n,large);
            set.add(n);
        }
        int small = 0 ;
        for(long i = 1 ; i <= large+1 ;i++){
            if(!set.contains(i)){
                return (int)i;
            }
        }
        return small+1;
        


    }
}