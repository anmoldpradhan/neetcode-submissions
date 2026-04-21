class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        hsh={}
        for idx,val in enumerate(nums):
            diff=target-val
            if diff in hsh:
                return [hsh[diff],idx]
            hsh[val]=idx