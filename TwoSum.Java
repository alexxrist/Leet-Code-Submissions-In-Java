// Second commit
/*
Given an array of integers "nums" and an integer "target",
return indices of the two numbers such that they add up to target.
You may assume that each input would have exactly one solution.

*/
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int num1 = 0, num2 = 1; // Indices for the returned result
        while(num1 < nums.length - 1) {
            if(nums[num1] + nums[num2] == target) // We found the solution
                break;
            else {
                if(num2 < nums.length - 1) // If it doesn't overflow
                    num2++;
                else {
                    num1++; //If it overflows, we just increment the first index, and then start over like before
                    num2 = num1 + 1;
                }
            }
        }

        return new int[] {num1, num2};
    }
}