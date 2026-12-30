class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }

        String[] mapping = {
                "", // 0
                "", // 1
                "abc", // 2
                "def", // 3
                "ghi", // 4
                "jkl", // 5
                "mno", // 6
                "pqrs", // 7
                "tuv", // 8
                "wxyz" // 9
        };

        backtrack(digits, new StringBuilder(), 0, res, mapping);
        return res;
    }

    void backtrack(String digits, StringBuilder current, int idx, List<String> res, String[] mapping) {
        if (idx == digits.length()) {
            res.add(current.toString());
            return;
        }

        String letters = mapping[digits.charAt(idx) - '0'];

        for (int i = 0; i < letters.length(); i++) {
            current.append(letters.charAt(i));

            backtrack(digits, current, idx + 1, res, mapping);

            current.deleteCharAt(current.length() - 1);
        }

    }
}