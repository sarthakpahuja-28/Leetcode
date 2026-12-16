class Solution {
    public void subsets(int [] nums,int idx,int size,List <Integer> li,    List<List<Integer>> lis){
        if(idx==size){
            lis.add(new ArrayList <> (li));
            return;
        }
        li.add(nums[idx]);
        subsets(nums,idx+1,size,li,lis);
        li.remove(li.size()-1);
        subsets(nums,idx+1,size,li,lis);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List <Integer> li = new ArrayList<> ();
        List<List<Integer>> lis = new ArrayList <> ();
        subsets(nums,0,nums.length,li,lis);
        return lis; 
    }
}