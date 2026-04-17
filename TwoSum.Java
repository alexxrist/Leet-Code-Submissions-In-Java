// Second commit
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int num1 = 0, num2 = 1;
        while(num1 < nums.length - 1) {
            if(nums[num1] + nums[num2] == target)
                break;
            else {
                if(num2 < nums.length - 1)
                    num2++;
                else {
                    num1++;
                    num2 = num1 + 1;
                }
            }
        }

        return new int[] {num1, num2};
    }
}