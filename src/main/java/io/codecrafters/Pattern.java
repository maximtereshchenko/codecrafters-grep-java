package io.codecrafters;

import java.util.Set;

interface Pattern {

    Set<CapturedGroups> capturedGroups(String input, CapturedGroups previous);
}
