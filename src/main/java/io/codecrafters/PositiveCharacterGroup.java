package io.codecrafters;

import java.util.List;

final class PositiveCharacterGroup implements RegularExpression {

    private final List<Character> allowed;

    PositiveCharacterGroup(List<Character> allowed) {
        this.allowed = allowed;
    }

    @Override
    public boolean matches(char character) {
        return allowed.contains(character);
    }
}
