class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(candidates);

        dfs(candidates, target, 0, current, result);

        return result;  

    }


    private void dfs(int[] candidates, int remaining, int index, List<Integer> current, List<List<Integer>> result) {

        if (remaining == 0){
            result.add(new ArrayList<>(current));
            return; 
        }

        if(remaining < 0 || index >= candidates.length){
            return;
        }

        current.add(candidates[index]);
        dfs(candidates, remaining - candidates[index],  index + 1, current, result);

        current.remove(current.size() - 1);

        while(index + 1 < candidates.length && candidates[index] == candidates[index + 1]){
            index++;             
        }

        dfs(candidates, remaining,  index + 1, current, result);


        

    }
}
