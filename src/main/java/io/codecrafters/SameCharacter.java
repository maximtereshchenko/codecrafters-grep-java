package io.codecrafters;

final class SameCharacter extends SingleCharacterPattern {

    private final char allowed;

    SameCharacter(char allowed) {
        this.allowed = allowed;
    }

    @Override
    public boolean matches(char character) {
        return character == allowed;
    }
}
