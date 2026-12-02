import java.util.*;

class Solution {
    public int romanToInt(String s) {
        int result = 0;

        Map<Character, Integer> romanValues = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
        );

        for (int i = 0; i < s.length(); i++) {
            int current = romanValues.get(s.charAt(i));

            if (i + 1 < s.length() && current < romanValues.get(s.charAt(i + 1)))
                result -= current;
            else
                result += current;
        }

        return result;
    }
}