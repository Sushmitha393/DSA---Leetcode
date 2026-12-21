class Solution {
    public int[] numberOfPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int sum = 0, count = 0;
        for (int key : map.keySet()) {
            int curr = map.get(key);

            count += curr / 2;
            sum += curr % 2;
        }

        return new int[] { count, sum };
    }
}