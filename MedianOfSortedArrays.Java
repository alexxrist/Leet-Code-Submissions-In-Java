/*Given two sorted arrays nums1 and nums2 of size m and n respectively,
 return the median of the two sorted arrays.
 The overall run time complexity should be O(log (m+n)).
*/

class Solution {
    public double findMedianSortedArrays(int [] nums1, int[] nums2) {
        if(nums1.length > nums2.length)
            return findMedianSortedArrays(nums2, nums1); // We want the first array to be the smaller in size

        int n = nums1.length;
        int m = nums2.length;

        int low = 0, high = n;
        while(low <= high) { // Binary search condition; does not change
            // PartitionX is the number we compute each time for the FIRST array, so that:
            // indices, whose elements are less or equal than the middle ones <= partitionX element(s) <= elements greater or equal than middle
            // PartitionY is computed in a different way, but it is similar to that, but it is for the SECOND array
            int partitionX = (low + high) / 2; // Like the middle in the binary search. 
            int partitionY = (n + m + 1) / 2 - partitionX; // We compute again, by taking the half of merged array and decreasing with the partitionX

            // maxX is the biggest number, from the left half of the partitionX. If partitionX is located at the start, we just put the min value.
            // Else, we just put the number that is located one step before partitionX
            int maxX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];

            // minX is the smallest number, from the right half of the partitionX. If partitionX is located at the end, we just put the max Value
            // Else, we just put the number that is located directly at partitionX
            int minX = (partitionX == n) ? Integer.MAX_VALUE : nums1[partitionX];

            // We work the same way as above, but for the second array and partitionY
            int maxY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minY = (partitionY == m) ? Integer.MAX_VALUE : nums2[partitionY];

            // We want both max values to be less than or equal to the min values.
            // That's because, based on our earlier restriction, the values left from the partition must be less than or equal
            // To the values that are located right from the partition.
            if(maxX <= minY && maxY <= minX) {
                if((n + m) % 2 == 0) { // If the whole size is an even number, we take the average value from the maxs and the mins
                    return ((double) Math.max(maxX, maxY) + (double) Math.min(minX, minY)) / 2.0;
                }
                else { // If the whole size is an odd number, we just take the max value, from the maxs we found before.
                    return (double) Math.max(maxX, maxY);
                }
            }
            else if(maxX > minY) // If the max value from the first array is greater than the minimum value from the second array,
                high = partitionX - 1; // then we just need to lower the number of elements the first partition will have.
            else // But if it's the other case, then we just need to increase the number of elements the first partition will have.
                low = partitionX + 1;
        }
    }
}