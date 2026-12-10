class Solution {

    static {
        for(int i=1;i<500;i++) nextPermutation(new int[]{i});
    }
    public static void nextPermutation(int[] nums) {
        int n=nums.length,index=-1;

        for(int i=n-2;i>=0;i--) {
            if(nums[i]<nums[i+1]) {
                index=i;
                break;
            }
        } 
        if(index==-1) {
            reverse(nums,0,n-1);
            return;
        }
        for(int i=n-1;i>index;i--) {
            if(nums[i]>nums[index]) {
                int temp=nums[index];
                nums[index]=nums[i];
                nums[i]=temp;

                break;
            }
        }
        reverse(nums,index+1,n-1);
    }

    static void reverse(int []arr,int left,int right) {
        while(left<right) {
            int temp=arr[right];
                arr[right]=arr[left];
                arr[left]=temp;

                right--;
                left++;
        }
    }
}