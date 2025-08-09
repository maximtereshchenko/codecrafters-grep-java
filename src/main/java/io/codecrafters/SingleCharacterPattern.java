package io.codecrafters;

import java.util.TreeSet;

abstract class SingleCharacterPattern implements Pattern {

    @Override
    public final TreeSet<Integer> matches(String input, int start) {
        var matches = new TreeSet<Integer>();
        if (start < input.length() && matches(input.charAt(start))) {
            matches.add(start + 1);
        }
        return matches;
    }

    abstract boolean matches(char character);
}
