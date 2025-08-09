package io.codecrafters;

import java.util.TreeSet;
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
    public TreeSet<Integer> matches(String input, int start) {
        var matches = new TreeSet<Integer>();
        if (start == function.apply(input)) {
            matches.add(start);
        }
        return matches;
    }
}
