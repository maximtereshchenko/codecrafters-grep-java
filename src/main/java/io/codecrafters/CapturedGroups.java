package io.codecrafters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

final class CapturedGroups {

    private static final int MATCH_GROUP_INDEX = 0;
    private final Map<Integer, Range> indexToEnd;

    private CapturedGroups(Map<Integer, Range> indexToEnd) {
        this.indexToEnd = indexToEnd;
    }

    CapturedGroups(int start) {
        this(Map.of(0, new Range(start, start)));
    }

    @Override
    public int hashCode() {
        return Objects.hash(indexToEnd);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        return object instanceof CapturedGroups that &&
                   Objects.equals(indexToEnd, that.indexToEnd);
    }

    int matchEnd() {
        return match().end();
    }

    CapturedGroups withMatchEnd(int end) {
        var copy = new HashMap<>(indexToEnd);
        copy.put(MATCH_GROUP_INDEX, new Range(match().start(), end));
        return new CapturedGroups(copy);
    }

    String match(String input) {
        var match = match();
        return input.substring(match.start(), match.end());
    }

    private Range match() {
        return indexToEnd.get(MATCH_GROUP_INDEX);
    }

    private record Range(int start, int end) {}
}
