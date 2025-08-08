package io.codecrafters;

import java.util.List;
import java.util.stream.IntStream;

final class RegularExpressionBuilder extends RegularExpressionBaseListener {

    private RegularExpression regularExpression;

    @Override
    public void enterNegativeCharacterGroup(
        RegularExpressionParser.NegativeCharacterGroupContext ctx
    ) {
        regularExpression = new NegativeCharacterGroup(
            positiveCharacterGroup(ctx.getText(), 2)
        );
    }

    @Override
    public void enterPositiveCharacterGroup(
        RegularExpressionParser.PositiveCharacterGroupContext ctx
    ) {
        regularExpression = positiveCharacterGroup(ctx.getText(), 1);
    }

    @Override
    public void enterDigit(RegularExpressionParser.DigitContext ctx) {
        regularExpression = new Digit();
    }

    @Override
    public void enterAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        regularExpression = new Alphanumeric();
    }

    @Override
    public void enterCharacter(RegularExpressionParser.CharacterContext ctx) {
        regularExpression = new SameCharacter(ctx.getText().charAt(0));
    }

    RegularExpression regularExpression() {
        return regularExpression;
    }

    private PositiveCharacterGroup positiveCharacterGroup(String text, int from) {
        return new PositiveCharacterGroup(characters(text, from));
    }

    private List<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .toList();
    }
}
