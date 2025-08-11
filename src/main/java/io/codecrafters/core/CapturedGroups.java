package io.codecrafters.core;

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
        return indexToEnd.get(MATCH_GROUP_INDEX).end();
    }

    CapturedGroups withMatchEnd(int end) {
        return with(MATCH_GROUP_INDEX, new Range(indexToEnd.get(MATCH_GROUP_INDEX).start(), end));
    }

    String match(String input) {
        return group(MATCH_GROUP_INDEX, input);
    }

    String group(int index, String original) {
        var range = indexToEnd.get(index);
        return original.substring(range.start(), range.end());
    }

    CapturedGroups withGroup(int index, int start) {
        return with(index, new Range(start, indexToEnd.get(MATCH_GROUP_INDEX).end()));
    }

    private CapturedGroups with(int index, Range range) {
        var copy = new HashMap<>(indexToEnd);
        copy.put(index, range);
        return new CapturedGroups(copy);
    }

    private record Range(int start, int end) {}
}
