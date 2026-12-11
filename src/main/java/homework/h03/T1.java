package homework.h03.t1;

// base
// https://leetcode.com/problems/roman-to-integer/
class Solution {
    public double average(int[] salary) {
        int sum = 0;
        int min = salary[0];
        int max = salary[0];

        for (int s : salary) {
            sum += s;

            if (s < min) {
                min = s;
            }

            if (s > max) {
                max = s;
            }
        }

        return (double) (sum - min - max) / (salary.length - 2);
    }
}
