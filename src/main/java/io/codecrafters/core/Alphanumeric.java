package io.codecrafters.core;

final class Alphanumeric extends SingleCharacterPattern {

    @Override
    boolean matches(char character) {
        return Character.isDigit(character) ||
                   Character.isAlphabetic(character) ||
                   character == '_';
    }
}
