class Solution {
    public void perm(int n,List <String> li,String ans){
        if(ans.length()==n*2){
            int count=0;
            for(int i=0;i<n*2;i++){
                if(count<0)return;
                if(ans.charAt(i)=='(') count++;
                else count--;

            }
            if((count)==0)li.add(ans);
            return;
        }
        if(ans.length()==0){
            perm(n,li,ans+"(");
        }
        else{
            perm(n,li,ans+"(");
            perm(n,li,ans+")");
        }
    }
    public List<String> generateParenthesis(int n) {
        List <String> li = new ArrayList<>();
        perm(n,li,"");
        return li;
    }
}