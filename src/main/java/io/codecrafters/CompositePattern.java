package io.codecrafters;

import java.util.List;
import java.util.Optional;

final class CompositePattern implements Pattern {

    private final List<Pattern> patterns;

    CompositePattern(List<Pattern> patterns) {
        this.patterns = patterns;
    }

    @Override
    public Optional<Integer> end(String input, int start) {
        var end = start;
        for (var pattern : patterns) {
            var next = pattern.end(input, end);
            if (next.isEmpty()) {
                return Optional.empty();
            }
            end = next.get();
        }
        return Optional.of(end);
    }
}
