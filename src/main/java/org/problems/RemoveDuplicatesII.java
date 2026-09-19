package org.problems;

public class RemoveDuplicatesII {

    public static void main (String ...args){
        RemoveDuplicatesII remDup = new RemoveDuplicatesII();

        int[] array = new int[]{0,0,1,1,1,1,2,2,3,3};
        int k = remDup.removeDuplicates(array);

        System.out.println(array);
        System.out.println(k);
        }

    public int removeDuplicates(int[] nums) {

        int pointer = 1;
        int previous = nums[0];
        int maxDup = 1;
        for(int i = 1; i < nums.length; i++){

            if(nums[i] == previous && maxDup ==1){
                nums[pointer] = nums[i];
                maxDup++;
                pointer++;
            }
            else if(nums[i] == previous && maxDup > 1){
                continue;
            }
            else if(nums[i] != previous){
                nums[pointer] = nums[i];
                maxDup =1;
                pointer++;
                previous= nums[i];
            }
        }



        return pointer;
    }

}
