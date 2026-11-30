class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> b = new HashSet<>();
        for (int i:nums){
            b.add(i);
        }
        
        if(b.size()==nums.length){
            return false;
        }
        else{
            return true;
        }

       

       


    }
}