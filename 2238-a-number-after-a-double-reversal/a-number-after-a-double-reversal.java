class Solution {
    public boolean isSameAfterReversals(int num) {
        int original = num;
        int rev1 = 0;
        while (num > 0) {
            rev1 = rev1 * 10 + num % 10;
            num = num / 10;
        }
        int temp = rev1;
        int rev2 = 0;
        while (temp > 0) {
            rev2 = rev2 * 10 + temp % 10;
            temp = temp / 10;
        }
        if (rev2 == original) {
            return true;
        } else {
            return false;
        }
    }
}