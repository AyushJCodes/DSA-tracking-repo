class Solution {
    public int thirdMax(int[] nums) {
        Integer max1=null;
        Integer max2 =null;
        Integer max3=null;

        for(int num:nums){
            int val = num;

            if((max1 != null && max1 == val) || (max2 != null && max2 == val) || (max3 != null && max3 == val)){
                continue;
            }

            if(max1 == null || val > max1){
                max3 = max2;
                max2 = max1;
                max1 = val;
            }
            else if(max2 == null || val > max2){
                max3 = max2;
                max2 = val;
            }
            else if(max3 == null || val > max3){
                max3 = val;
            }
        }

        return max3 != null ? max3 : max1;
    }
}