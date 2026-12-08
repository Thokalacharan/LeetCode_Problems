class Solution {
    public int findDuplicate(int[] nums) {

        // for (int i = 0; i < nums.length; i++) {
        //     int count = 0;
        //     for (int j = 0; j < nums.length; j++) {

        //         if (nums[i] == nums[j]) {
        //             count++;
        //         }
        //         if (count == 2)
        //             return nums[i];
        //     }

        // }
        // return 0;

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            if(set.contains(num)){
                return num;
            }
            else{
                set.add(num);
            }
        }
        return 0;
    }
}