package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.Deque;

final class RepeatedPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;

    RepeatedPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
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
}
