package io.codecrafters;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class PatternBuilder extends RegularExpressionBaseListener {

    private final List<Pattern> patterns = new ArrayList<>();

    @Override
    public void exitNegativeCharacterGroup(
        RegularExpressionParser.NegativeCharacterGroupContext ctx
    ) {
        patterns.add(CharacterGroup.negative(characters(ctx.getText(), 2)));
    }

    @Override
    public void exitPositiveCharacterGroup(
        RegularExpressionParser.PositiveCharacterGroupContext ctx
    ) {
        patterns.add(CharacterGroup.positive(characters(ctx.getText(), 1)));
    }

    @Override
    public void exitDigit(RegularExpressionParser.DigitContext ctx) {
        patterns.add(new Digit());
    }

    @Override
    public void exitAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        patterns.add(new Alphanumeric());
    }

    @Override
    public void exitLineStart(RegularExpressionParser.LineStartContext ctx) {
        patterns.add(LineAnchor.start());
    }

    @Override
    public void exitLineEnd(RegularExpressionParser.LineEndContext ctx) {
        patterns.add(LineAnchor.end());
    }

    @Override
    public void exitCharacter(RegularExpressionParser.CharacterContext ctx) {
        patterns.add(new SameCharacter(ctx.getText().charAt(0)));
    }

    Pattern pattern() {
        if (patterns.isEmpty()) {
            throw new IllegalStateException();
        }
        if (patterns.size() == 1) {
            return patterns.getFirst();
        }
        return new CompositePattern(patterns);
    }

    private Set<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .collect(Collectors.toSet());
    }
}
