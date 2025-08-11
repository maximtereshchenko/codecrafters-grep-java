package io.codecrafters.core;

final class Digit extends SingleCharacterPattern {

    @Override
    public boolean matches(char character) {
        return Character.isDigit(character);
    }
}
