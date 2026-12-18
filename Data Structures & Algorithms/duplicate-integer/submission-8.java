class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> checkDupli = new HashSet();
        for(int n : nums) {
            boolean exists = checkDupli.add(n);
            if(!exists) {
                return true;
            }
        }
            return false;
    }

}