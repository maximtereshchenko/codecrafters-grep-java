grammar RegularExpression;

regularExpression: pattern+ EOF;
pattern: subpattern quantifier?;
subpattern:
    negativeCharacterGroup |
    positiveCharacterGroup |
    lineStart |
    lineEnd |
    digit |
    alphanumeric |
    character |
    anyCharacter;
quantifier: ONE_OR_MORE_QUANTIFIER | ZERO_OR_ONE_QUANTIFIER;
negativeCharacterGroup: NEGATIVE_CHARACTER_GROUP;
positiveCharacterGroup: POSITIVE_CHARACTER_GROUP;
lineStart: LINE_START;
lineEnd: LINE_END;
digit: DIGIT;
alphanumeric: ALPHANUMERIC;
character: CHARACTER;
anyCharacter: ANY_CHARACTER;

NEGATIVE_CHARACTER_GROUP: '[' '^' ~']'+ ']';
POSITIVE_CHARACTER_GROUP: '[' ~']'+ ']';
DIGIT: '\\' 'd';
ALPHANUMERIC: '\\' 'w';
LINE_START: '^';
LINE_END: '$';
ONE_OR_MORE_QUANTIFIER: '+';
ZERO_OR_ONE_QUANTIFIER: '?';
ANY_CHARACTER: '.';
CHARACTER: .;
