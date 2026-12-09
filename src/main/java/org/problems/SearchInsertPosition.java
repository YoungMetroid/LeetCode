package org.problems;

public class SearchInsertPosition {


    public int searchInsert(int[] nums, int target){
        int l = 0;
        int r = nums.length;
        int i = -1;
        while(l<=r){

            i = l + (r-l)/2;

            if(nums[i] == target) return i;

            if(nums[i] < target){
                l = i+1;
            }
            else{
                r = i-1;
            }
        }

        return nums[i]  < target ? i+1 : i;
    }
}
