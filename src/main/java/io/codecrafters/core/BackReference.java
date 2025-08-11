package io.codecrafters.core;

import java.util.Set;

final class BackReference implements Pattern {

    private final int index;

    BackReference(int index) {
        this.index = index;
    }

    @Override
    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        var group = previous.group(index, input);
        var start = previous.matchEnd();
        var end = start + group.length();
        if (end > input.length() || !input.substring(start, end).equals(group)) {
            return Set.of();
        }
        return Set.of(previous.withMatchEnd(end));
    }
}
