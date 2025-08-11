package io.codecrafters.core;

import java.util.Set;

abstract class SingleCharacterPattern implements Pattern {

    @Override
    public final Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous) {
        var match = previous.matchEnd();
        if (match < input.length() && matches(input.charAt(match))) {
            return Set.of(previous.withMatchEnd(match + 1));
        }
        return Set.of();
    }

    abstract boolean matches(char character);
}
