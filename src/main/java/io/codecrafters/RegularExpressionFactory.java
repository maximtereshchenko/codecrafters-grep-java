package io.codecrafters;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

final class RegularExpressionFactory {

    RegularExpression regularExpression(String regularExpression) {
        var builder = new PatternBuilder();
        new ParseTreeWalker()
            .walk(
                builder,
                regularExpressionParser(regularExpression).regularExpression()
            );
        return new RegularExpression(builder.pattern());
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
