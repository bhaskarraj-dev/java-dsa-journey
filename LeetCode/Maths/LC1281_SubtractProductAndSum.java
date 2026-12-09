// LeetCode 1281 - Subtract the Product and Sum of Digits of an Integer (Easy)
// https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
// Time: O(d), d = number of digits   Space: O(1)

class Solution {
    public int subtractProductAndSum(int n) {
        int product = 1;
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            product = product * rem;
            sum = sum + rem;
            n = n / 10;
        }

        return product - sum;
    }
}