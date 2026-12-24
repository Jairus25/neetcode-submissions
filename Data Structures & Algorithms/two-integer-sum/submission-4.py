class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        g=dict()
        for i in range(len(nums)):
            complement = target - nums[i]

            if(complement in list(g.keys())):
                return [g.get(complement),i]
            
            g[nums[i]]=i

        return []
        