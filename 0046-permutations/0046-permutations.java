class Solution {
    public void perm(int [] nums ,int size,int idx,
    boolean arr [],ArrayList <Integer> li, List<List<Integer>> list ){
      if(idx == size){
        list.add(new ArrayList <> (li));
        
        return;
      }
      for(int i=0;i<size;i++){
        if(!arr[i]){
            arr[i]=true;
            li.add(nums[i]);
            idx=idx+1;
            perm(nums,size,idx,arr,li,list);
            li.remove(li.size()-1);
            idx=idx-1;
            arr[i]=false;
        }
      }
    }
    public List<List<Integer>> permute(int[] nums) {
        ArrayList <Integer> li = new ArrayList<>();
        int size=nums.length;
        List <List<Integer>> list = new ArrayList <>();
        boolean [] arr =new boolean[size];
        perm(nums,size,0,arr,li,list);
        return list;
    }
}