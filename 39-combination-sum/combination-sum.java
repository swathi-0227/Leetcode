class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
    List<List<Integer>> res=new ArrayList<>();
        f(0,target,new ArrayList<>(), candidates,res);
        return res;
    }
    public void f(int ind, int t, ArrayList<Integer> temp, int[] arr, List<List<Integer>>
    res){
        if(ind == arr.length) {
            if(t == 0){
                res.add(new ArrayList<>(temp));
            }
            return;
        }
        if(arr[ind] <= t){
            temp.add(arr[ind]);
            f(ind,t-arr[ind],temp,arr,res);
            temp.remove(temp.size()-1);
        }
        f(ind+1,t,temp,arr,res);
    }
       

}

