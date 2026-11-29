class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length){
            return intersect(nums2, nums1);
        }

        Map<Integer, Integer> freq = new HashMap<>();
        for(int num:nums1){
            freq.put(num, freq.getOrDefault(num,0)+1);
        }

        int[] res = new int[nums1.length];
        int k=0;
        for(int num:nums2){
            int count = freq.getOrDefault(num,0);
            if(count>0){
                res[k++] = num;
                freq.put(num, count-1);
            }
        }

        int[] ans = new int[k];
        for(int i=0; i<k;i++){
            ans[i] = res[i];
        }
        
        return ans;
    }
}