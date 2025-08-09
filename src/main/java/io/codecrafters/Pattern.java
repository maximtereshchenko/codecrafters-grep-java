package io.codecrafters;

import java.util.TreeSet;

interface Pattern {

    TreeSet<Integer> matches(String input, int start);
}
