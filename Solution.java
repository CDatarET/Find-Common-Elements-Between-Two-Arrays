class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<Integer>();
        HashSet<Integer> set2 = new HashSet<Integer>();
        int[] ret = {0, 0};

        for(int n : nums1){
            set1.add(n);
        }

        for(int n : nums2){
            set2.add(n);
            if(set1.contains(n)){
                ret[1]++;
            }
        }

        for(int n : nums1){
            if(set2.contains(n)){
                ret[0]++;
            }
        }

        return(ret);
    }
}
