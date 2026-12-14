class Solution {
    public void sub(int [] nums, int idx, int size,
     List <Integer> li,List<List<Integer>> lists){
          if(idx==size){
            lists.add(new ArrayList <> (li));
            return;
          }
          li.add(nums[idx]);
          sub(nums,idx+1,size,li,lists);
          li.remove(li.size()-1);
          sub(nums,idx+1,size,li,lists);
     }
    public List<List<Integer>> subsets(int[] nums) {
        List <Integer> li =new ArrayList <>();
        List <List<Integer>> lists = new ArrayList <> ();
        // Collections.sort(lists);
        sub(nums,0,nums.length,li,lists);
        return lists;
    }
}