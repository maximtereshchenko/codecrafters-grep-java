package io.codecrafters;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

final class RegularExpressionTests {

    private final RegularExpressionFactory factory = new RegularExpressionFactory();

    @ParameterizedTest
    @CsvSource(
        textBlock = """
                    a, a, true
                    Z, Z, true
                    1, 1, true
                    ' ', ' ', true
                    _, _, true
                    a, b, false
                    1, 2, false
                    ' ', a, false
                    _, a, false
                    """
    )
    void givenCharacterRegularExpression_thenExpectedBoolean(
        char character,
        String regularExpression,
        boolean expected
    ) {
        assertThat(factory.regularExpression(regularExpression).matches(character))
            .isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(
        textBlock = """
                    1, true
                    2, true
                    3, true
                    4, true
                    5, true
                    6, true
                    7, true
                    8, true
                    9, true
                    0, true
                    a, false
                    Z, false
                    ' ', false
                    _, false
                    """
    )
    void givenAnyDigitRegularExpression_thenExpectedBoolean(
        char character,
        boolean expected
    ) {
        assertThat(factory.regularExpression("\\d").matches(character))
            .isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(
        textBlock = """
                    1, true
                    a, true
                    Z, true
                    _, true
                    ' ', false
                    /, false
                    """
    )
    void givenAlphanumericRegularExpression_thenExpectedBoolean(
        char character,
        boolean expected
    ) {
        assertThat(factory.regularExpression("\\w").matches(character))
            .isEqualTo(expected);
    }
}
