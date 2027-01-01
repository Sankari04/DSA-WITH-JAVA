class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int condition=nums.length/2;
        for(int num:nums){
        int count= map.getOrDefault(num,0)+1;
        if(count>condition)
        {
            return num;
        }
        map.put(num,count);
        
        }
        return -1;
    }
}
