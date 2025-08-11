package io.codecrafters.core;

import java.util.Set;
import java.util.function.Function;

final class LineAnchor implements Pattern {

    private final Function<String, Integer> function;

    private LineAnchor(Function<String, Integer> function) {
        this.function = function;
    }

    static Pattern start() {
        return new LineAnchor(input -> 0);
    }

    static Pattern end() {
        return new LineAnchor(String::length);
    }

    @Override
    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        if (previous.matchEnd() == function.apply(input)) {
            return Set.of(previous);
        }
        return Set.of();
    }
}
