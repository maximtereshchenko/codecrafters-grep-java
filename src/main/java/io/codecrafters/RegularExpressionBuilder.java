package io.codecrafters;

import java.util.stream.IntStream;

final class RegularExpressionBuilder extends RegularExpressionBaseListener {

    private RegularExpression regularExpression;

    @Override
    public void enterPositiveCharacterGroup(
        RegularExpressionParser.PositiveCharacterGroupContext ctx
    ) {
        var text = ctx.getText();
        regularExpression = new PositiveCharacterGroup(
            IntStream.rangeClosed(1, text.length() - 1)
                .mapToObj(text::charAt)
                .toList()
        );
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
}
