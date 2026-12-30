class Solution {
    public int[] plusOne(int[] digits) {
        int[] answer = new int[digits.length + 1];

        answer[digits.length] = digits[digits.length - 1] + 1;

        if(answer[digits.length] > 9) {
            answer[digits.length] -= 10;
            answer[digits.length - 1] = 1;
        }

        for(int i = digits.length - 1; i > 0; i--) {
            int cur = digits[i - 1] + answer[i];

            if(cur > 9) {
                answer[i - 1]++;
                answer[i] = cur - 10;
            } else {
                answer[i] = cur;
            }
        }

        if(answer[0] == 0) {
            return Arrays.copyOfRange(answer, 1, answer.length);
        }

        return answer;
    }
}