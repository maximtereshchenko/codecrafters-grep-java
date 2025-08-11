package io.codecrafters.core;

import java.util.Set;
import java.util.function.UnaryOperator;

final class CharacterGroup extends SingleCharacterPattern {

    private final Set<Character> characters;
    private final UnaryOperator<Boolean> operator;

    private CharacterGroup(Set<Character> characters, UnaryOperator<Boolean> operator) {
        this.characters = characters;
        this.operator = operator;
    }

    static Pattern positive(Set<Character> allowed) {
        return new CharacterGroup(allowed, UnaryOperator.identity());
    }

    static Pattern negative(Set<Character> prohibited) {
        return new CharacterGroup(prohibited, match -> !match);
    }

    @Override
    public boolean matches(char character) {
        return operator.apply(characters.contains(character));
    }
}
