package io.codecrafters;

final class Alphanumeric implements RegularExpression {

    @Override
    public boolean matches(char character) {
        return Character.isDigit(character) ||
                   Character.isAlphabetic(character) ||
                   character == '_';
    }
}
