package io.codecrafters;

final class NegativeCharacterGroup implements RegularExpression {

    private final PositiveCharacterGroup original;

    NegativeCharacterGroup(PositiveCharacterGroup original) {
        this.original = original;
    }

    @Override
    public boolean matches(char character) {
        return !original.matches(character);
    }
}
