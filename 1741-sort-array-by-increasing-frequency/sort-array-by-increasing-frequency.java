class Solution {
    public int[] frequencySort(int[] nums) {
        int[] freq = new int[201];
        for (int i = 0; i < nums.length; i++) {
            freq[nums[i] + 100]++;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                int a = nums[j];
                int b = nums[j + 1];
                int fa = freq[a + 100];
                int fb = freq[b + 100];
                if (fa > fb || (fa == fb && a < b)) {
                    nums[j] = b;
                    nums[j + 1] = a;
                }
            }
        }
        return nums;
    }
}