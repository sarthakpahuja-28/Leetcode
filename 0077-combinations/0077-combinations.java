class Solution {
    public void comb(int n,int idx,int k,
    List <Integer> li,List<List<Integer>> lists,boolean [] arr){
        if(idx==k){
            lists.add(new ArrayList <> (li));
            return;
        }
        for(int i=1;i<=n;i++){
            if (!li.isEmpty() &&
                i <= li.get(li.size() - 1)) {
                continue;
            }
            if(!arr[i]){

                arr[i]=true;
                li.add(i);
                comb(n,idx+1,k,li,lists,arr);
                li.remove(li.size()-1);
                arr[i]=false;
            }
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> li = new ArrayList <> ();
        List<List<Integer>> lists = new ArrayList <> ();
        boolean [] arr = new boolean[n+1];
        comb(n,0,k,li,lists,arr);
        if(n==k && lists.size()>1){
            lists.remove(lists.size()-1);
        }
        return lists; 
    }
}