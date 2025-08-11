package io.codecrafters.core;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class CompositePattern implements Pattern {

    private final List<Pattern> patterns;

    private CompositePattern(List<Pattern> patterns) {
        this.patterns = patterns;
    }

    static Pattern from(List<Pattern> patterns) {
        if (patterns.size() < 2) {
            throw new IllegalArgumentException();
        }
        return new CompositePattern(patterns);
    }

    @Override
    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        return capturedGroups(input, previous, 0);
    }

    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous, int index) {
        if (index == patterns.size()) {
            return Set.of(previous);
        }
        var capturedGroups = new HashSet<CapturedGroups>();
        for (var fromPattern : patterns.get(index).capturedGroups(input, previous)) {
            capturedGroups.addAll(capturedGroups(input, fromPattern, index + 1));
        }
        return capturedGroups;
    }
}
