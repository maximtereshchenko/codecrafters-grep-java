package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class LineAnchorPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    LineAnchorPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitLineStart(RegularExpressionParser.LineStartContext ctx) {
        stack.offerLast(LineAnchor.start());
    }

    @Override
    public void exitLineEnd(RegularExpressionParser.LineEndContext ctx) {
        stack.offerLast(LineAnchor.end());
    }
}
