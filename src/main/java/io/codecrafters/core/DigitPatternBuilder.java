package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class DigitPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    DigitPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitDigit(RegularExpressionParser.DigitContext ctx) {
        stack.offerLast(new Digit());
    }
}
