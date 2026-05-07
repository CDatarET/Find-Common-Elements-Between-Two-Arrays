public class Solution {
    public int[] FindIntersectionValues(int[] nums1, int[] nums2) {
        HashSet<int> set1 = new HashSet<int>();
        HashSet<int> set2 = new HashSet<int>();
        int[] ret = {0, 0};

        foreach(int n in nums1) set1.Add(n);

        foreach(int n in nums2){
            set2.Add(n);
            if(set1.Contains(n)) ret[1]++;
        }

        foreach(int n in nums1) if(set2.Contains(n)) ret[0]++;

        return(ret);
    }
}
