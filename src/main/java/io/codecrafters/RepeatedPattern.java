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
        return matches(input, start, 1);
    }

    private LinkedHashSet<Integer> matches(String input, int start, int repetition) {
        var matches = new LinkedHashSet<Integer>();
        if (repetition > maximum) {
            return matches;
        }
        for (var match : pattern.matches(input, start)) {
            if (repetition >= minimum) {
                matches.add(match);
                matches.addAll(matches(input, match, repetition + 1));
            }
        }
        return matches;
    }
}
