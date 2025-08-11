package io.codecrafters.core;

import java.util.Set;

interface Pattern {

    Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous);
}
