package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

final class CompositePatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;
    private final Deque<Integer> compositeStartIndexes;

    CompositePatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
        this.compositeStartIndexes = new ArrayDeque<>();
    }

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
}
