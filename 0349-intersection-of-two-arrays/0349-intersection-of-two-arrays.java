class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        if(nums1.length >nums2.length){
            return intersection(nums2,nums1);
        }

        Set<Integer> seen = new HashSet<>();
        for(int num: nums1){
            seen.add(num);
        }

        Set<Integer> common = new HashSet<>();
        for(int num:nums2){
            if(seen.contains(num)){
                common.add(num);
            }
        }

        int[] res = new int[common.size()];
        int k=0;
        for(int num:common){
            res[k++] = num;
        }

        return res;
    }
}