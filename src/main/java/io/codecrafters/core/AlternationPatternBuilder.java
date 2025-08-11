package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class AlternationPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    AlternationPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitAlternation(RegularExpressionParser.AlternationContext ctx) {
        stack.offerLast(new Alternation(stack.removeLast(), stack.removeLast()));
    }
}
