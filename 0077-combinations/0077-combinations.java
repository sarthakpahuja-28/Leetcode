class Solution {
    public void comb(int start,int n,int k,
    List <Integer> li,List<List<Integer>> lists){
        if(li.size()==k){
            lists.add(new ArrayList <> (li));
            return;
        }
        for(int i=start;i<=n;i++){
                li.add(i);
                comb(i+1,n,k,li,lists);
                li.remove(li.size()-1);        
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> li = new ArrayList <> ();
        List<List<Integer>> lists = new ArrayList <> ();
        boolean [] arr = new boolean[n+1];
        comb(1,n,k,li,lists);
        return lists; 
    }
}