class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int num = entry.getKey();
            int count = entry.getValue();

            if (count > nums.length / 3) {
                list.add(num);
            }
        }
        return list;
    }
}
