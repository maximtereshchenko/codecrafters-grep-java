package io.codecrafters;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class PatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack = new ArrayDeque<>();

    @Override
    public void exitRegularExpression(RegularExpressionParser.RegularExpressionContext ctx) {
        if (stack.size() > 1) {
            var copy = List.copyOf(stack);
            stack.clear();
            stack.offerLast(CompositePattern.from(copy));
        }
    }

    @Override
    public void exitPattern(RegularExpressionParser.PatternContext ctx) {
        if (ctx.ONE_OR_MORE_QUANTIFIER() == null) {
            return;
        }
        stack.offerLast(new RepeatedPattern(stack.removeLast(), 1, Integer.MAX_VALUE));
    }

    @Override
    public void exitNegativeCharacterGroup(
        RegularExpressionParser.NegativeCharacterGroupContext ctx
    ) {
        stack.offerLast(CharacterGroup.negative(characters(ctx.getText(), 2)));
    }

    @Override
    public void exitPositiveCharacterGroup(
        RegularExpressionParser.PositiveCharacterGroupContext ctx
    ) {
        stack.offerLast(CharacterGroup.positive(characters(ctx.getText(), 1)));
    }

    @Override
    public void exitDigit(RegularExpressionParser.DigitContext ctx) {
        stack.offerLast(new Digit());
    }

    @Override
    public void exitAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        stack.offerLast(new Alphanumeric());
    }

    @Override
    public void exitLineStart(RegularExpressionParser.LineStartContext ctx) {
        stack.offerLast(LineAnchor.start());
    }

    @Override
    public void exitLineEnd(RegularExpressionParser.LineEndContext ctx) {
        stack.offerLast(LineAnchor.end());
    }

    @Override
    public void exitCharacter(RegularExpressionParser.CharacterContext ctx) {
        stack.offerLast(new SameCharacter(ctx.getText().charAt(0)));
    }

    Pattern pattern() {
        return stack.removeLast();
    }

    private Set<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .collect(Collectors.toSet());
    }
}
