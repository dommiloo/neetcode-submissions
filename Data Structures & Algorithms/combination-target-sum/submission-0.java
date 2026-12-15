class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target)  {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>(); 

        dfs(nums, target, 0, current, result);

        return result; 

        
    }

    private void dfs (
        int[] candidates,
        int remaining, 
        int index,
        List<Integer> current,
        List<List<Integer>> result) {

        

        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;

        }

        

        if (remaining < 0 || index == candidates.length){
            return;
        }


        current.add(candidates[index]);
        dfs(candidates, remaining - candidates[index], index, current, result);

        current.remove(current.size() - 1);

        dfs(candidates, remaining, index + 1, current, result);



        }    
}
