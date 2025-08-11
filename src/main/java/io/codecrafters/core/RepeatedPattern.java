package io.codecrafters.core;

import java.util.HashSet;
import java.util.Set;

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
    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        return capturedGroups(input, previous, 0);
    }

    private Set<CapturedGroups> capturedGroups(
        String input,
        CapturedGroups previous,
        int repeated
    ) {
        var capturedGroups = new HashSet<CapturedGroups>();
        if (repeated > maximum) {
            return capturedGroups;
        }
        if (repeated >= minimum) {
            capturedGroups.add(previous);
        }
        for (var fromPattern : pattern.capturedGroups(input, previous)) {
            capturedGroups.addAll(capturedGroups(input, fromPattern, repeated + 1));
        }
        return capturedGroups;
    }
}
