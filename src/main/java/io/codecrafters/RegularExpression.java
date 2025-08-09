package io.codecrafters;

import java.util.Optional;
import java.util.stream.IntStream;

final class RegularExpression {

    private final Pattern pattern;

    RegularExpression(Pattern pattern) {
        this.pattern = pattern;
    }

    Optional<String> match(String input) {
        return IntStream.rangeClosed(0, input.length())
                   .mapToObj(start ->
                                 pattern.end(input, start)
                                     .map(end -> input.substring(start, end))
                   )
                   .flatMap(Optional::stream)
                   .findAny();
    }
}
