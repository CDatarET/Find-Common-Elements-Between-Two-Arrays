class Solution:
    def findIntersectionValues(self, nums1, nums2):
        set1 = set(nums1)
        set2 = set(nums2)
        ret = [0, 0]

        for n in nums1:
            if n in set2:
                ret[0] += 1
        
        for n in nums2:
            if n in set1:
                ret[1] += 1
        
        return ret
