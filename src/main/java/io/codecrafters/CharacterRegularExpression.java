package io.codecrafters;

final class CharacterRegularExpression implements RegularExpression {

    private final char expected;

    CharacterRegularExpression(char expected) {
        this.expected = expected;
    }

    @Override
    public boolean matches(char character) {
        return character == expected;
    }
}
