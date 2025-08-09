package io.codecrafters;

import java.util.LinkedHashSet;

final class Alternation implements Pattern {

    private final Pattern left;
    private final Pattern right;

    Alternation(Pattern left, Pattern right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public LinkedHashSet<Integer> matches(String input, int start) {
        var matches = new LinkedHashSet<Integer>();
        matches.addAll(left.matches(input, start));
        matches.addAll(right.matches(input, start));
        return matches;
    }
}
