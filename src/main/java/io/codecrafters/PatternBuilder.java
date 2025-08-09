package io.codecrafters;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class PatternBuilder extends RegularExpressionBaseListener {

    private Pattern pattern;

    @Override
    public void enterNegativeCharacterGroup(
        RegularExpressionParser.NegativeCharacterGroupContext ctx
    ) {
        pattern = CharacterGroup.negative(characters(ctx.getText(), 2));
    }

    @Override
    public void enterPositiveCharacterGroup(
        RegularExpressionParser.PositiveCharacterGroupContext ctx
    ) {
        pattern = CharacterGroup.positive(characters(ctx.getText(), 1));
    }

    @Override
    public void enterDigit(RegularExpressionParser.DigitContext ctx) {
        pattern = new Digit();
    }

    @Override
    public void enterAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        pattern = new Alphanumeric();
    }

    @Override
    public void enterCharacter(RegularExpressionParser.CharacterContext ctx) {
        pattern = new SameCharacter(ctx.getText().charAt(0));
    }

    Pattern pattern() {
        return pattern;
    }

    private Set<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .collect(Collectors.toSet());
    }
}
