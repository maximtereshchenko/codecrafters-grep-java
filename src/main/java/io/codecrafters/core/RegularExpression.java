package io.codecrafters.core;

import java.util.Optional;

public interface RegularExpression {

    Optional<String> match(String input);
}
