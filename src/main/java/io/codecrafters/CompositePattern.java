package io.codecrafters;

import java.util.List;
import java.util.TreeSet;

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
    public TreeSet<Integer> matches(String input, int start) {
        return matches(input, start, 0);
    }

    public TreeSet<Integer> matches(String input, int start, int currentPattern) {
        var matches = new TreeSet<Integer>();
        if (currentPattern == patterns.size()) {
            matches.add(start);
            return matches;
        }
        for (var match : patterns.get(currentPattern).matches(input, start)) {
            matches.addAll(matches(input, match, currentPattern + 1));
        }
        return matches;
    }
}
