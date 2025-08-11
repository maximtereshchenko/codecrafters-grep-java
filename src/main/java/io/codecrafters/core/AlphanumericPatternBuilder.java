package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class AlphanumericPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    AlphanumericPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        stack.offerLast(new Alphanumeric());
    }
}
