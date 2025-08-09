package io.codecrafters;

import java.util.TreeSet;

final class Alternation implements Pattern {

    private final Pattern left;
    private final Pattern right;

    Alternation(Pattern left, Pattern right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public TreeSet<Integer> matches(String input, int start) {
        var matches = new TreeSet<Integer>();
        matches.addAll(left.matches(input, start));
        matches.addAll(right.matches(input, start));
        return matches;
    }
}
