package io.codecrafters;

import io.codecrafters.core.RegularExpression;
import io.codecrafters.core.RegularExpressionCompiler;

import java.util.Optional;

final class FakeCompiler implements RegularExpressionCompiler {

    @Override
    public RegularExpression regularExpression(String regularExpression) {
        return value -> {
            if (value.equals("match")) {
                return Optional.of(value);
            }
            return Optional.empty();
        };
    }
}
