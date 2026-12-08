class Solution {
    public void perm(int [] nums , int idx , boolean [] arr,
     ArrayList <Integer> li,List<List<Integer>> list){
            if(idx==nums.length){
                list.add(new ArrayList<>(li));
                return;
            }
            for(int i=0;i<nums.length;i++){
                if(!arr[i]){
                    arr[i]=true;
                    idx+=1;
                    li.add(nums[i]);
                    perm(nums,idx,arr,li,list);
                    idx-=1;
                    li.remove(li.size()-1);
                    arr[i]=false;
                }
            }
     }
    public List<List<Integer>> permute(int[] nums) {
        ArrayList <Integer> li=new ArrayList<>();
        List<List <Integer>> list =new ArrayList<>();
        boolean [] arr =new boolean [nums.length];
        perm(nums,0,arr,li,list);
        return list;
    }
}