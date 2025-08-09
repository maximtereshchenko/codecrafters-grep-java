package io.codecrafters;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class PatternBuilder extends RegularExpressionBaseListener {

    private final List<Pattern> patterns = new ArrayList<>();

    @Override
    public void enterNegativeCharacterGroup(
        RegularExpressionParser.NegativeCharacterGroupContext ctx
    ) {
        patterns.add(CharacterGroup.negative(characters(ctx.getText(), 2)));
    }

    @Override
    public void enterPositiveCharacterGroup(
        RegularExpressionParser.PositiveCharacterGroupContext ctx
    ) {
        patterns.add(CharacterGroup.positive(characters(ctx.getText(), 1)));
    }

    @Override
    public void enterDigit(RegularExpressionParser.DigitContext ctx) {
        patterns.add(new Digit());
    }

    @Override
    public void enterAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        patterns.add(new Alphanumeric());
    }

    @Override
    public void enterCharacter(RegularExpressionParser.CharacterContext ctx) {
        patterns.add(new SameCharacter(ctx.getText().charAt(0)));
    }

    Pattern pattern() {
        return new CompositePattern(patterns);
    }

    private Set<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .collect(Collectors.toSet());
    }
}
