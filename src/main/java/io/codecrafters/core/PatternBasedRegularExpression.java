package io.codecrafters.core;

import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.IntStream;

final class PatternBasedRegularExpression implements RegularExpression {

    private final Pattern pattern;

    PatternBasedRegularExpression(Pattern pattern) {
        this.pattern = pattern;
    }

    @Override
    public Optional<String> match(String input) {
        return IntStream.rangeClosed(0, input.length())
                   .mapToObj(start -> pattern.capturedGroups(input, new CapturedGroups(start)))
                   .flatMap(Collection::stream)
                   .map(capturedGroups -> capturedGroups.match(input))
                   .max(Comparator.comparingInt(String::length));
    }
}
