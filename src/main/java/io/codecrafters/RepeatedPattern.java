package io.codecrafters;

import java.util.LinkedHashSet;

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
    public LinkedHashSet<Integer> matches(String input, int start) {
        return matches(input, start, 0);
    }

    private LinkedHashSet<Integer> matches(String input, int start, int repeated) {
        var matches = new LinkedHashSet<Integer>();
        if (repeated > maximum) {
            return matches;
        }
        if (repeated >= minimum) {
            matches.add(start);
        }
        for (var match : pattern.matches(input, start)) {
            matches.addAll(matches(input, match, repeated + 1));
        }
        return matches;
    }
}
