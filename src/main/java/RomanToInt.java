import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RomanToInt {
    public int romanToInt(String s) {
        Map<String, Integer> romanMap = new HashMap<>();
        romanMap.put("I", 1);
        romanMap.put("IV", 4);
        romanMap.put("V", 5);
        romanMap.put("IX", 9);
        romanMap.put("X", 10);
        romanMap.put("XL", 40);
        romanMap.put("L", 50);
        romanMap.put("XC", 90);
        romanMap.put("C", 100);
        romanMap.put("CD", 400);
        romanMap.put("D", 500);
        romanMap.put("CM", 900);
        romanMap.put("M", 1000);

        String regex = "M|CM|D|CD|C|XC|L|XL|X|IX|V|IV|I";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(s);

        int total = 0;

        while(matcher.find()) {
            String token = matcher.group();

            int value = romanMap.get(token);
            total += value;
        }
        return total;
    }
}
