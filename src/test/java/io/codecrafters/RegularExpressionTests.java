package io.codecrafters;

import io.codecrafters.core.AntlrCompiler;
import io.codecrafters.core.RegularExpressionCompiler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

final class RegularExpressionTests {

    private final RegularExpressionCompiler compiler = new AntlrCompiler();

    @ParameterizedTest
    @CsvSource(
        textBlock = """
                    1, 1, 1
                    a, a, a
                    A, A, A
                    ' ', ' ', ' '
                    _, _, _
                    @, @, @
                    1, a,
                    a, z,
                    A, Z,
                    ' ', 1,
                    _, A,
                    @, _,
                    '', @,
                    
                    1, \\d, 1
                    2, \\d, 2
                    3, \\d, 3
                    4, \\d, 4
                    5, \\d, 5
                    6, \\d, 6
                    7, \\d, 7
                    8, \\d, 8
                    9, \\d, 9
                    0, \\d, 0
                    a, \\d,
                    A, \\d,
                    ' ', \\d,
                    _, \\d,
                    @, \\d,
                    '', \\d,
                    
                    1, \\w, 1
                    a, \\w, a
                    A, \\w, A
                    _, \\w, _
                    ' ', \\w,
                    @, \\w,
                    '', \\w,
                    
                    1, [1], 1
                    a, [a], a
                    A, [A], A
                    ' ', [ ], ' '
                    _, [_], _
                    @, [@], @
                    1, [a],
                    a, [z],
                    A, [Z],
                    ' ', [1],
                    _, [A],
                    @, [_],
                    '', [@],
                    1, [123], 1
                    a, [abc], a
                    A, [ABC], A
                    ' ', [1 a], ' '
                    _, [Z_@], _
                    @, [1@_], @
                    1, [abc],
                    a, [xyz],
                    A, [XYZ],
                    ' ', [1a_],
                    _, [A 1],
                    @, [ _Z],
                    
                    1, [^a], 1
                    a, [^z], a
                    A, [^Z], A
                    ' ', [^1], ' '
                    _, [^A], _
                    @, [^_], @
                    1, [^1],
                    a, [^a],
                    A, [^A],
                    ' ', [^ ],
                    _, [^_],
                    @, [^@],
                    '', [^1],
                    1, [^abc], 1
                    a, [^xyz], a
                    A, [^XYZ], A
                    ' ', [^1a_], ' '
                    _, [^A 1], _
                    @, [^ _Z], @
                    1, [^123],
                    a, [^abc],
                    A, [^ABC],
                    ' ', [^1 a],
                    _, [^Z_@],
                    @, [^1@_],
                    
                    a_A_1, A_1, A_1
                    a_A_1, \\w\\d, _1
                    a_A_1, [abc]\\w[ABC]\\w[123], a_A_1
                    a_A_1, [^xyz]\\w[^XYZ], a_A
                    
                    '', ^, ''
                    a, ^a, a
                    A, A^,
                    
                    '', $, ''
                    '', ^$, ''
                    @, @$, @
                    _, $_,
                    
                    a, a+, a
                    aabb, a+, aa
                    12, \\d+, 12
                    A, a+,
                    '', Z+,
                    @@@, @+@, @@@
                    
                    a, a?, a
                    12, \\d?, 1
                    @@@, @?@, @@
                    XYZ, Y1?Z, YZ
                    
                    1, ., 1
                    a, ., a
                    A, ., A
                    ' ', ., ' '
                    _, ., _
                    @, ., @
                    '', .,
                    
                    a, (a|b), a
                    Z, (Y|Z), Z
                    @ 123, @ (123|___), @ 123
                    z, (x|y|z), z
                    123, (abc|ABC|123)?, 123
                    1, (@|_),
                    
                    abc abc, (abc) \\1, abc abc
                    xyz xyz, (\\w+) \\1, xyz xyz
                    1 a @ 1 a _, (\\d) (\\w) @ \\1 \\2 _, 1 a @ 1 a _
                    123 @_Z, (\\d+) \\1,
                    1 a @ 2 a _, (\\d) (\\w) @ \\1 \\2 _,
                    AB ABAB AB, ((AB) \\2)\\1, AB ABAB AB
                    """
    )
    void givenRegularExpression_thenExpectedMatch(
        String input,
        String regularExpression,
        String match
    ) {
        assertThat(compiler.regularExpression(regularExpression).match(input))
            .isEqualTo(Optional.ofNullable(match));
    }

    @Test
    void givenSyntaxError_thenExceptionThrown() {
        assertThatThrownBy(() -> compiler.regularExpression(""))
            .isInstanceOf(IllegalStateException.class);
    }
}
