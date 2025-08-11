package io.codecrafters.core;

import java.util.HashSet;
import java.util.Set;

final class Alternation implements Pattern {

    private final Pattern left;
    private final Pattern right;

    Alternation(Pattern left, Pattern right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        var capturedGroups = new HashSet<CapturedGroups>();
        capturedGroups.addAll(left.capturedGroups(input, previous));
        capturedGroups.addAll(right.capturedGroups(input, previous));
        return capturedGroups;
    }
}
