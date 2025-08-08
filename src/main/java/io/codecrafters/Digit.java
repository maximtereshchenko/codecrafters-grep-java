package io.codecrafters;

final class Digit implements RegularExpression {

    @Override
    public boolean matches(char character) {
        return Character.isDigit(character);
    }
}
