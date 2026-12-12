class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int i = 0;
        int j = n-1;

        int max = Integer.MIN_VALUE;
        int smax= Integer.MAX_VALUE;

        if(Math.abs(nums[i])>Math.abs(nums[j])){
            max = nums[i];
            i++;
        }else{
            max = nums[j];
            j--;
        }

        if(Math.abs(nums[i])>Math.abs(nums[j])){
            smax = nums[i];
            i++;
        }else{
            smax = nums[j];
            j--;
        }

        long pro = (long)max * (long)(smax);

        if(pro<0) pro *= (long)-100000;
        else pro *= (long)100000;

        return pro;
    }
}