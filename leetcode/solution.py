class Solution:
    def removeDuplicates(self, nums):
        for i in len(nums) - 1:
            if nums[i] == nums[i + 1]:
                nums.remove(nums)
        
        return len(nums)