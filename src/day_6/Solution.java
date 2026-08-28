package day_6;

public class Solution {
    public void rotate(int nums[],int k){
        k=k%nums.length;
        //step_1 reverse complete arary
        reverse(nums, 0, nums.length - 1);
        //step_2 revese first k elment
        reverse(nums,0,k-1);
        //step 3 reverse remaning elements
        reverse(nums,k,nums.length-1);
    }
    public void reverse(int []nums,int left,int right){
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }

    }
}
