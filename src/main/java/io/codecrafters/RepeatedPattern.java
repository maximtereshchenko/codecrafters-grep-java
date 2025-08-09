package io.codecrafters;

import java.util.Optional;

final class RepeatedPattern implements Pattern {

    private final Pattern pattern;
    private final int minimum;
    private final int maximum;

    RepeatedPattern(Pattern pattern, int minimum, int maximum) {
        this.pattern = pattern;
        this.minimum = minimum;
        this.maximum = maximum;
    }

    @Override
    public Optional<Integer> end(String input, int start) {
        var end = start;
        for (var i = 0; i < maximum; i++) {
            var next = pattern.end(input, end);
            if (next.isEmpty()) {
                if (i < minimum) {
                    return Optional.empty();
                }
                break;
            }
            end = next.get();
        }
        return Optional.of(end);
    }
}
