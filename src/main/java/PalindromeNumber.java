public class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;
        String numberStr = String.valueOf(x);
        if (numberStr.length() == 1) return true;
        String left = numberStr.substring(0, numberStr.length() / 2);
        String right = numberStr.substring(numberStr.length() / 2 + numberStr.length() % 2);
        return left.contentEquals(new StringBuilder(right).reverse());
    }
}
