import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Calculator {

    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        String delimiter = ",|\n";
        String numbersToParse = numbers;

        if (numbers.startsWith("//")) {
            Matcher matcher = Pattern.compile("//(.*?)\n(.*)", Pattern.DOTALL).matcher(numbers);
            if (matcher.matches()) {
                String delimiterSection = matcher.group(1);
                numbersToParse = matcher.group(2);

                if (delimiterSection.startsWith("[") && delimiterSection.endsWith("]")) {
                    Matcher bracketsMatcher = Pattern.compile("\\[(.*?)\\]").matcher(delimiterSection);
                    List<String> delimiters = new ArrayList<>();
                    while (bracketsMatcher.find()) {
                        delimiters.add(Pattern.quote(bracketsMatcher.group(1)));
                    }
                    delimiter = String.join("|", delimiters);
                } else {
                    delimiter = Pattern.quote(delimiterSection);
                }
            }
        }

        String[] tokens = numbersToParse.split(delimiter);
        List<Integer> negativeNumbers = new ArrayList<>();
        int sum = 0;

        for (String token : tokens) {
            if (!token.isEmpty()) {
                int number = Integer.parseInt(token);
                if (number < 0) {
                    negativeNumbers.add(number);
                } else if (number <= 1000) {
                    sum += number;
                }
            }
        }

        if (!negativeNumbers.isEmpty()) {
            String negativesString = negativeNumbers.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException("negatives not allowed: " + negativesString);
        }

        return sum;
    }
}