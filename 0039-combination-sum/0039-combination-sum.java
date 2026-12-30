class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        fun(candidates, target, 0, candidates.length, 0, res, new ArrayList<>());
        return res;
    }

    void fun(int[] a, int tar, int idx, int n, int sum, List<List<Integer>> res, List<Integer> diary) {
        if (idx == n) {
            if (sum == tar) {
                res.add(new ArrayList(diary));
            }
            return;
        }

        fun(a, tar, idx + 1, n, sum, res, diary);

        if (sum + a[idx] <= tar) {
            diary.add(a[idx]);
            sum = sum + a[idx];
            fun(a, tar, idx, n, sum, res, diary);
            diary.remove(diary.size() - 1);
            sum = sum - a[idx];
        }

    }
}