package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;

import java.util.ArrayDeque;
import java.util.Deque;

final class GroupPatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;
    private final Deque<Integer> indexes;
    private int index;

    GroupPatternBuilder(Deque<Pattern> stack) {
        this.stack = stack;
        this.indexes = new ArrayDeque<>();
        this.index = 1;
    }

    @Override
    public void enterGroup(RegularExpressionParser.GroupContext ctx) {
        indexes.offerLast(index++);
    }

    @Override
    public void exitGroup(RegularExpressionParser.GroupContext ctx) {
        stack.offerLast(new Group(indexes.removeLast(), stack.removeLast()));
    }
}
