class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        

        Set<List<Integer>> ans = new HashSet<>();
        int n = nums.length;
        for(int i =0;i<n;i++){
            Set<Integer> set = new HashSet<>();
            for(int j = i+1 ; j < n ;j++){
                
                if(set.contains(-(nums[i]+nums[j]))){
                    List<Integer> cur = new ArrayList<>(Arrays.asList(nums[i],nums[j],-(nums[i]+nums[j])));
                    Collections.sort(cur);
                    ans.add(cur);
                }
                set.add(nums[j]);
            }
        }

        List<List<Integer>> list = new ArrayList<>();
        for(List<Integer> a: ans){
            list.add(a);
        }
        return list;
    }
}