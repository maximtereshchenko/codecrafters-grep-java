package io.codecrafters;

import java.util.Optional;

final class LineAnchor implements Pattern {

    @Override
    public Optional<Integer> end(String input, int start) {
        if (start == 0) {
            return Optional.of(start);
        }
        return Optional.empty();
    }
}
