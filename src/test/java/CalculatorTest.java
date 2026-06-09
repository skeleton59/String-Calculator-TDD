import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void shouldReturnZeroWhenEmptyStringGiven() {
        assertThat(calculator.add("")).isEqualTo(0);
    }

    @Test
    public void shouldReturnNumberWhenSingleNumberGiven() {
        assertThat(calculator.add("1")).isEqualTo(1);
    }

    @Test
    public void shouldReturnSumWhenTwoNumbersGiven() {
        assertThat(calculator.add("1,2")).isEqualTo(3);
    }

    @Test
    public void shouldReturnSumWhenMultipleNumbersGiven() {
        assertThat(calculator.add("1,2,3,4,5")).isEqualTo(15);
    }

    @Test
    public void shouldHandleNewLinesAsDelimiters() {
        assertThat(calculator.add("1\n2,3")).isEqualTo(6);
    }

    @Test
    public void shouldHandleCustomDelimiter() {
        assertThat(calculator.add("//;\n1;2")).isEqualTo(3);
    }

    @Test
    public void shouldThrowExceptionWhenNegativeNumbersGiven() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("1,-2,3,-4");
        });
        assertThat(exception.getMessage()).isEqualTo("negatives not allowed: -2, -4");
    }

    @Test
    public void shouldIgnoreNumbersGreaterThan1000() {
        assertThat(calculator.add("2,1001")).isEqualTo(2);
    }

    @Test
    public void shouldHandleCustomDelimitersOfAnyLength() {
        assertThat(calculator.add("//[***]\n1***2***3")).isEqualTo(6);
    }

    @Test
    public void shouldHandleMultipleCustomDelimiters() {
        assertThat(calculator.add("//[*][%]\n1*2%3")).isEqualTo(6);
    }

    @Test
    public void shouldHandleMultipleCustomDelimitersOfAnyLength() {
        assertThat(calculator.add("//[abc][xyz]\n1abc2xyz3")).isEqualTo(6);
    }
}