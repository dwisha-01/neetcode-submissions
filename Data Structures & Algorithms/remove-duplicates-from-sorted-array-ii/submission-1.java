class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for(int key : map.keySet()) {
            map.put(key, Math.min(map.get(key), 2));
        }

        int k = 0;

        for(int i = 0; i < n; i++) {
            if(map.get(nums[i]) > 0) {
                nums[k] = nums[i];
                k++;
                map.put(nums[i], map.get(nums[i]) - 1);
            }
        }

        return k;
    }
}