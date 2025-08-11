package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class CharacterPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    CharacterPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitCharacter(RegularExpressionParser.CharacterContext ctx) {
        stack.offerLast(new SameCharacter(ctx.getText().charAt(0)));
    }
}
