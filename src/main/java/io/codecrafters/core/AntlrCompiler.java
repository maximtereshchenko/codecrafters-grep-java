package io.codecrafters.core;

import io.codecrafters.RegularExpressionLexer;
import io.codecrafters.RegularExpressionParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

public final class AntlrCompiler implements RegularExpressionCompiler {

    @Override
    public RegularExpression regularExpression(String regularExpression) {
        var builder = new PatternBuilder();
        new ParseTreeWalker()
            .walk(
                builder,
                regularExpressionParser(regularExpression).regularExpression()
            );
        return new PatternBasedRegularExpression(builder.pattern());
    }

    private RegularExpressionParser regularExpressionParser(String regularExpression) {
        var regularExpressionParser = new RegularExpressionParser(
            new CommonTokenStream(
                new RegularExpressionLexer(
                    CharStreams.fromString(regularExpression)
                )
            )
        );
        regularExpressionParser.removeErrorListeners();
        regularExpressionParser.addErrorListener(new ExceptionThrowingErrorListener());
        return regularExpressionParser;
    }
}
