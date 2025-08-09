package io.codecrafters;

import java.util.LinkedHashSet;

interface Pattern {

    LinkedHashSet<Integer> matches(String input, int start);
}
