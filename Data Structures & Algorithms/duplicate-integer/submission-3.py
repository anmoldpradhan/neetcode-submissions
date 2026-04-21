class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        nums.sort()
        if(len(nums)<=1):
            return False
        for x in range(len(nums)):
            if nums[x]==nums[x-1]:
                return True
        return False