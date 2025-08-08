package io.codecrafters;

final class AlphanumericRegularExpression implements RegularExpression {

    @Override
    public boolean matches(char character) {
        return Character.isDigit(character) ||
                   Character.isAlphabetic(character) ||
                   character == '_';
    }
}
