package io.codecrafters.core;

import java.util.Set;
import java.util.stream.Collectors;

final class Group implements Pattern {

    private final int index;
    private final Pattern original;

    Group(int index, Pattern original) {
        this.index = index;
        this.original = original;
    }

    @Override
    public Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        return original.capturedGroups(input, previous)
                   .stream()
                   .map(capturedGroups -> capturedGroups.withGroup(index, previous.matchEnd()))
                   .collect(Collectors.toSet());
    }
}
