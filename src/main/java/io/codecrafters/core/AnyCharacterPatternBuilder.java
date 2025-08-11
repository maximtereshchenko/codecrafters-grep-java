package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class AnyCharacterPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    AnyCharacterPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitAnyCharacter(RegularExpressionParser.AnyCharacterContext ctx) {
        stack.offerLast(new AnyCharacter());
    }
}
