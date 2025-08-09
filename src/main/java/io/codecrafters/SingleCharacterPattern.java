package io.codecrafters;

import java.util.Optional;

abstract class SingleCharacterPattern implements Pattern {

    @Override
    public final Optional<Integer> end(String input, int start) {
        if (matches(input.charAt(start))) {
            return Optional.of(start + 1);
        }
        return Optional.empty();
    }

    abstract boolean matches(char character);
}
