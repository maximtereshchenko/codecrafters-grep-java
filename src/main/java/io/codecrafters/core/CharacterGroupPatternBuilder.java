package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class CharacterGroupPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    CharacterGroupPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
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

    private Set<Character> characters(String text, int from) {
        return IntStream.range(from, text.length() - 1)
                   .mapToObj(text::charAt)
                   .collect(Collectors.toSet());
    }
}
