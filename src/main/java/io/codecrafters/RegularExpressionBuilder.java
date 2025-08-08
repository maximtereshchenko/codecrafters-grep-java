package io.codecrafters;

final class RegularExpressionBuilder extends RegularExpressionBaseListener {

    private RegularExpression regularExpression;

    @Override
    public void enterCharacter(RegularExpressionParser.CharacterContext ctx) {
        regularExpression = new CharacterRegularExpression(ctx.getText().charAt(0));
    }

    @Override
    public void enterAnyDigit(RegularExpressionParser.AnyDigitContext ctx) {
        regularExpression = new AnyDigitRegularExpression();
    }

    RegularExpression regularExpression() {
        return regularExpression;
    }
}
