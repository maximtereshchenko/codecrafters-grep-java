package io.codecrafters.core;

import io.codecrafters.RegularExpressionBaseListener;
import io.codecrafters.RegularExpressionParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;

final class PatternBuilder extends RegularExpressionBaseListener {

    private final Deque<Pattern> stack;
    private final Set<RegularExpressionBaseListener> listeners;

    private PatternBuilder(Deque<Pattern> stack, Set<RegularExpressionBaseListener> listeners) {
        this.stack = stack;
        this.listeners = listeners;
    }

    static PatternBuilder newInstance() {
        var stack = new ArrayDeque<Pattern>();
        return new PatternBuilder(
            stack,
            Set.of(
                new AlphanumericPatternBuilder(stack),
                new AlternationPatternBuilder(stack),
                new AnyCharacterPatternBuilder(stack),
                new BackReferencePatternBuilder(stack),
                new CharacterGroupPatternBuilder(stack),
                new CharacterPatternBuilder(stack),
                new CompositePatternBuilder(stack),
                new DigitPatternBuilder(stack),
                new GroupPatternBuilder(stack),
                new LineAnchorPatternBuilder(stack),
                new RepeatedPatternBuilder(stack)
            )
        );
    }

    @Override
    public void enterRegularExpression(RegularExpressionParser.RegularExpressionContext ctx) {
        listeners.forEach(listener -> listener.enterRegularExpression(ctx));
    }

    @Override
    public void exitRegularExpression(RegularExpressionParser.RegularExpressionContext ctx) {
        listeners.forEach(listener -> listener.exitRegularExpression(ctx));
    }

    @Override
    public void enterPattern(RegularExpressionParser.PatternContext ctx) {
        listeners.forEach(listener -> listener.enterPattern(ctx));
    }

    @Override
    public void exitPattern(RegularExpressionParser.PatternContext ctx) {
        listeners.forEach(listener -> listener.exitPattern(ctx));
    }

    @Override
    public void enterCompositePattern(RegularExpressionParser.CompositePatternContext ctx) {
        listeners.forEach(listener -> listener.enterCompositePattern(ctx));
    }

    @Override
    public void exitCompositePattern(RegularExpressionParser.CompositePatternContext ctx) {
        listeners.forEach(listener -> listener.exitCompositePattern(ctx));
    }

    @Override
    public void enterRepeatedPattern(RegularExpressionParser.RepeatedPatternContext ctx) {
        listeners.forEach(listener -> listener.enterRepeatedPattern(ctx));
    }

    @Override
    public void exitRepeatedPattern(RegularExpressionParser.RepeatedPatternContext ctx) {
        listeners.forEach(listener -> listener.exitRepeatedPattern(ctx));
    }

    @Override
    public void enterAlternation(RegularExpressionParser.AlternationContext ctx) {
        listeners.forEach(listener -> listener.enterAlternation(ctx));
    }

    @Override
    public void exitAlternation(RegularExpressionParser.AlternationContext ctx) {
        listeners.forEach(listener -> listener.exitAlternation(ctx));
    }

    @Override
    public void enterBasePattern(RegularExpressionParser.BasePatternContext ctx) {
        listeners.forEach(listener -> listener.enterBasePattern(ctx));
    }

    @Override
    public void exitBasePattern(RegularExpressionParser.BasePatternContext ctx) {
        listeners.forEach(listener -> listener.exitBasePattern(ctx));
    }

    @Override
    public void enterQuantifier(RegularExpressionParser.QuantifierContext ctx) {
        listeners.forEach(listener -> listener.enterQuantifier(ctx));
    }

    @Override
    public void exitQuantifier(RegularExpressionParser.QuantifierContext ctx) {
        listeners.forEach(listener -> listener.exitQuantifier(ctx));
    }

    @Override
    public void enterGroup(RegularExpressionParser.GroupContext ctx) {
        listeners.forEach(listener -> listener.enterGroup(ctx));
    }

    @Override
    public void exitGroup(RegularExpressionParser.GroupContext ctx) {
        listeners.forEach(listener -> listener.exitGroup(ctx));
    }

    @Override
    public void enterNegativeCharacterGroup(RegularExpressionParser.NegativeCharacterGroupContext ctx) {
        listeners.forEach(listener -> listener.enterNegativeCharacterGroup(ctx));
    }

    @Override
    public void exitNegativeCharacterGroup(RegularExpressionParser.NegativeCharacterGroupContext ctx) {
        listeners.forEach(listener -> listener.exitNegativeCharacterGroup(ctx));
    }

    @Override
    public void enterPositiveCharacterGroup(RegularExpressionParser.PositiveCharacterGroupContext ctx) {
        listeners.forEach(listener -> listener.enterPositiveCharacterGroup(ctx));
    }

    @Override
    public void exitPositiveCharacterGroup(RegularExpressionParser.PositiveCharacterGroupContext ctx) {
        listeners.forEach(listener -> listener.exitPositiveCharacterGroup(ctx));
    }

    @Override
    public void enterLineStart(RegularExpressionParser.LineStartContext ctx) {
        listeners.forEach(listener -> listener.enterLineStart(ctx));
    }

    @Override
    public void exitLineStart(RegularExpressionParser.LineStartContext ctx) {
        listeners.forEach(listener -> listener.exitLineStart(ctx));
    }

    @Override
    public void enterLineEnd(RegularExpressionParser.LineEndContext ctx) {
        listeners.forEach(listener -> listener.enterLineEnd(ctx));
    }

    @Override
    public void exitLineEnd(RegularExpressionParser.LineEndContext ctx) {
        listeners.forEach(listener -> listener.exitLineEnd(ctx));
    }

    @Override
    public void enterDigit(RegularExpressionParser.DigitContext ctx) {
        listeners.forEach(listener -> listener.enterDigit(ctx));
    }

    @Override
    public void exitDigit(RegularExpressionParser.DigitContext ctx) {
        listeners.forEach(listener -> listener.exitDigit(ctx));
    }

    @Override
    public void enterAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        listeners.forEach(listener -> listener.enterAlphanumeric(ctx));
    }

    @Override
    public void exitAlphanumeric(RegularExpressionParser.AlphanumericContext ctx) {
        listeners.forEach(listener -> listener.exitAlphanumeric(ctx));
    }

    @Override
    public void enterBackReference(RegularExpressionParser.BackReferenceContext ctx) {
        listeners.forEach(listener -> listener.enterBackReference(ctx));
    }

    @Override
    public void exitBackReference(RegularExpressionParser.BackReferenceContext ctx) {
        listeners.forEach(listener -> listener.exitBackReference(ctx));
    }

    @Override
    public void enterCharacter(RegularExpressionParser.CharacterContext ctx) {
        listeners.forEach(listener -> listener.enterCharacter(ctx));
    }

    @Override
    public void exitCharacter(RegularExpressionParser.CharacterContext ctx) {
        listeners.forEach(listener -> listener.exitCharacter(ctx));
    }

    @Override
    public void enterAnyCharacter(RegularExpressionParser.AnyCharacterContext ctx) {
        listeners.forEach(listener -> listener.enterAnyCharacter(ctx));
    }

    @Override
    public void exitAnyCharacter(RegularExpressionParser.AnyCharacterContext ctx) {
        listeners.forEach(listener -> listener.exitAnyCharacter(ctx));
    }

    @Override
    public void enterEveryRule(ParserRuleContext ctx) {
        listeners.forEach(listener -> listener.enterEveryRule(ctx));
    }

    @Override
    public void exitEveryRule(ParserRuleContext ctx) {
        listeners.forEach(listener -> listener.exitEveryRule(ctx));
    }

    @Override
    public void visitTerminal(TerminalNode node) {
        listeners.forEach(listener -> listener.visitTerminal(node));
    }

    @Override
    public void visitErrorNode(ErrorNode node) {
        listeners.forEach(listener -> listener.visitErrorNode(node));
    }

    Pattern pattern() {
        return stack.removeLast();
    }
}
