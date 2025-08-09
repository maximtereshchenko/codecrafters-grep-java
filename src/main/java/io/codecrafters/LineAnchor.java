package io.codecrafters;

import java.util.Optional;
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
    public Optional<Integer> end(String input, int start) {
        if (start == function.apply(input)) {
            return Optional.of(start);
        }
        return Optional.empty();
    }
}
