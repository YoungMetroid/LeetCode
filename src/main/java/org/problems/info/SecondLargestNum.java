package org.problems.info;

public class SecondLargestNum {
    //Find 2nd largest number from an array without using sort()

    public static void main(String []args){
        SecondLargestNum sln = new SecondLargestNum();


        System.out.println( sln.findSecondLargestNum(new int[]{-734, 5821, 147, 9634, -412, 7288, 3056, 891, 9999, -87, 4217, 674, 8123, 256, 5409, -923, 733, 6198, 3842, 1075, 947, 8562, -301, 4926, 2187, 7764, 53, 6310, 349, 9821, 1654, -678, 7045, 2893, 512, 8367, 421, 965, 5992, 7401, -156, 3188, 6777, 204, 9234, 385, 5610, 1498, 8088, -45, 2716, 699, 9786, 4332, 126, 7455, -812, 5904, 3277, 864, 9102, 1863, 6534, -267, 4719, 755, 998, 6821, 2439, 8176, 92, 5347, 391, 7294, -589, 2753, 6432, 1187, 9506, 306, 8015, 4468, -771, 218, 5743, 934, 6890, 1523, 963, 7532, -128, 2864, 6157, 407, 8451, 1976, 524, 9328, -356, 7082, 3649, 881}));

    }

    public int findSecondLargestNum(int[] nums){

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > max){
                secondMax = max;
                max = nums[i];
            }
            else if(nums[i] < max && nums[i] > secondMax){
                secondMax = nums[i];
            }
        }
        return secondMax == Integer.MIN_VALUE ? max : secondMax;
    }
}
