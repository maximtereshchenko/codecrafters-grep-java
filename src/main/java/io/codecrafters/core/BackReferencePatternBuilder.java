package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class BackReferencePatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    BackReferencePatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
    }

    @Override
    public void exitBackReference(RegularExpressionParser.BackReferenceContext ctx) {
        stack.offerLast(
            new BackReference(
                Integer.parseInt(ctx.BACK_REFERENCE().getText().substring(1))
            )
        );
    }
}
