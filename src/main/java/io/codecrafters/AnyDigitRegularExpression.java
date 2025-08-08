package io.codecrafters;

final class AnyDigitRegularExpression implements RegularExpression {

    @Override
    public boolean matches(char character) {
        return Character.isDigit(character);
    }
}
