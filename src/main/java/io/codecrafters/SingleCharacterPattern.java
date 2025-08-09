package io.codecrafters;

import java.util.LinkedHashSet;

abstract class SingleCharacterPattern implements Pattern {

    @Override
    public final LinkedHashSet<Integer> matches(String input, int start) {
        var matches = new LinkedHashSet<Integer>();
        if (start < input.length() && matches(input.charAt(start))) {
            matches.add(start + 1);
        }
        return matches;
    }

    abstract boolean matches(char character);
}
