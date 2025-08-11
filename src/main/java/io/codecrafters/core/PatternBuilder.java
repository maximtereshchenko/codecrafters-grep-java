package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class PatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack = new ArrayDeque<>();
    //TODO
    private final Deque<Integer> compositeStartIndexes = new ArrayDeque<>();
    private final Deque<Integer> groupIndexes = new ArrayDeque<>();
    //TODO
    private int groupIndex = 1;

    @Override
    public void enterCompositePattern(RegularExpressionParser.CompositePatternContext ctx) {
        compositeStartIndexes.offerLast(stack.size());
    }

    @Override
    public void exitCompositePattern(RegularExpressionParser.CompositePatternContext ctx) {
        var start = compositeStartIndexes.removeLast();
        if (stack.size() - start > 1) {
            var patterns = new ArrayList<Pattern>();
            while (stack.size() != start) {
                patterns.addFirst(stack.removeLast());
            }
            stack.offerLast(CompositePattern.from(patterns));
        }
    }

    @Override
    public void exitRepeatedPattern(RegularExpressionParser.RepeatedPatternContext ctx) {
        var quantifier = ctx.quantifier();
        if (quantifier == null) {
            return;
        }
        stack.offerLast(
            new RepeatedPattern(stack.removeLast(), minimum(quantifier), maximum(quantifier))
        );
    }

    @Override
    public void exitAlternation(RegularExpressionParser.AlternationContext ctx) {
        stack.offerLast(new Alternation(stack.removeLast(), stack.removeLast()));
    }

    @Override
    public void enterGroup(RegularExpressionParser.GroupContext ctx) {
        groupIndexes.offerLast(groupIndex++);
    }

    @Override
    public void exitGroup(RegularExpressionParser.GroupContext ctx) {
        stack.offerLast(new Group(groupIndexes.removeLast(), stack.removeLast()));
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
    public void exitLineStart(RegularExpressionParser.LineStartContext ctx) {
        stack.offerLast(LineAnchor.start());
    }

    @Override
    public void exitLineEnd(RegularExpressionParser.LineEndContext ctx) {
        stack.offerLast(LineAnchor.end());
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
    public void exitBackReference(RegularExpressionParser.BackReferenceContext ctx) {
        stack.offerLast(
            new BackReference(
                Integer.parseInt(ctx.BACK_REFERENCE().getText().substring(1))
            )
        );
    }

    @Override
    public void exitCharacter(RegularExpressionParser.CharacterContext ctx) {
        stack.offerLast(new SameCharacter(ctx.getText().charAt(0)));
    }

    @Override
    public void exitAnyCharacter(RegularExpressionParser.AnyCharacterContext ctx) {
        stack.offerLast(new AnyCharacter());
    }

    Pattern pattern() {
        return stack.removeLast();
    }

    private int minimum(RegularExpressionParser.QuantifierContext quantifier) {
        if (quantifier.ZERO_OR_ONE_QUANTIFIER() != null) {
            return 0;
        }
        if (quantifier.ONE_OR_MORE_QUANTIFIER() != null) {
            return 1;
        }
        throw new IllegalArgumentException();
    }

    private int maximum(RegularExpressionParser.QuantifierContext quantifier) {
        if (quantifier.ZERO_OR_ONE_QUANTIFIER() != null) {
            return 1;
        }
        if (quantifier.ONE_OR_MORE_QUANTIFIER() != null) {
            return Integer.MAX_VALUE;
        }
        throw new IllegalArgumentException();
    }

    private Set<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .collect(Collectors.toSet());
    }
}
