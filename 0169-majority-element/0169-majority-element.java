class Solution {
    public int majorityElement(int[] nums) {

    // HashMap<Integer,Integer> map = new HashMap<>();
    //     int n = nums.length;

    //     for(int ch : nums){

    //         map.put(ch,map.getOrDefault(ch,0)+1);


    //     }
    //     for(int i=0;i<n;i++){
    //         int ch = nums[i];

    //         if(map.get(ch)>n/2){
    //             return ch;
    //         }
    //     }
    //     return -1;

    // int n = nums.length;

    // for(int i=0;i<n;i++){
    //     int count = 0;
    //     for(int j=0;j<n;j++){
    //         if(nums[i] == nums[j]){
    //             count++;
    //         }
    //     }
    //         if(count > n/2) return nums[i];
    // }
    // return -1;

    int n = nums.length;

    int count = 0;

    int major = 0;

    for(int x : nums){
        if(count == 0){
            major = x;
        }
        if(major == x){
            count++;
        }else{
            count--;
        }
    }
        return major;
    }
}