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
                    ], [a], false
                    """
    )
    void givenSameCharacterRegularExpression_thenExpectedBoolean(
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
    void givenDigitRegularExpression_thenExpectedBoolean(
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

    @ParameterizedTest
    @CsvSource(
        textBlock = """
                    1, [1], true
                    a, [a], true
                    Z, [Z], true
                    _, [_], true
                    ' ', [ ], true
                    /, [/], true
                    1, [123], true
                    a, [abc], true
                    Z, [XYZ], true
                    _, [_|a], true
                    ' ', [1 a], true
                    /, [1/a], true
                    1, [a], false
                    a, [1], false
                    Z, [a], false
                    _, [ ], false
                    ' ', [_], false
                    1, [abc], false
                    a, [123], false
                    Z, [ABC], false
                    _, [ /|], false
                    ' ', [/_|], false
                    """
    )
    void givenPositiveCharacterGroupRegularExpression_thenExpectedBoolean(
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
                    1, [^a], true
                    a, [^1], true
                    Z, [^z], true
                    _, [^a], true
                    ' ', [^Z], true
                    /, [^_], true
                    1, [^abc], true
                    a, [^ABC], true
                    Z, [^abc], true
                    _, [^|/-], true
                    ' ', [^1a_], true
                    /, [^1_Z], true
                    1, [^1], false
                    a, [^a], false
                    Z, [^Z], false
                    _, [^_], false
                    ' ', [^ ], false
                    1, [^123], false
                    a, [^abc], false
                    Z, [^XYZ], false
                    _, [^_/|], false
                    ' ', [^/ _], false
                    """
    )
    void givenNegativeCharacterGroupRegularExpression_thenExpectedBoolean(
        char character,
        String regularExpression,
        boolean expected
    ) {
        assertThat(factory.regularExpression(regularExpression).matches(character))
            .isEqualTo(expected);
    }
}
