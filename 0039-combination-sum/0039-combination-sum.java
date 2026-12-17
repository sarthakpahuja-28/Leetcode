
import java.util.*;

class Solution {
        public void find(int idx,int[] candidates,int target,List<List<Integer>> ans,ArrayList<Integer> arr){
        if(target == 0){
            ans.add(new ArrayList<>(arr));
            return ;
        }
        for(int i=idx;i<candidates.length;i++){
              if (candidates[i] == 0) continue;
             if (candidates[i] > target) break;
            arr.add(candidates[i]);
            find(i,candidates,target-candidates[i],ans,arr);
            arr.remove(arr.size()-1);
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        find(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
}
