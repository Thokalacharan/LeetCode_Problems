class Solution {
    public int removeDuplicates(int[] nums) {

        // int n = nums.length;

        // int i=0;
        // for(int j=1;j<n;j++){
        //     if(nums[i] != nums[j]){
        //         nums[i+1] = nums[j];
        //         i++;
        //     }
        // }
        // return (i+1);

        TreeSet<Integer> set  = new TreeSet<>();

        for( int x : nums){

            set.add(x);
        }

        int i=0;

        for(int x : set){

            nums[i] = x;
            i++;
        }
        return set.size();

     
    }
}
