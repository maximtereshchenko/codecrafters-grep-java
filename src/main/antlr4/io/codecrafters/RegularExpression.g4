grammar RegularExpression;

regularExpression: pattern+ EOF;
pattern: subpattern quantifier?;
subpattern:
    negativeCharacterGroup |
    positiveCharacterGroup |
    digit |
    alphanumeric |
    lineStart |
    lineEnd |
    character;
quantifier: ONE_OR_MORE_QUANTIFIER | ZERO_OR_ONE_QUANTIFIER;
negativeCharacterGroup: NEGATIVE_CHARACTER_GROUP;
positiveCharacterGroup: POSITIVE_CHARACTER_GROUP;
digit: DIGIT;
alphanumeric: ALPHANUMERIC;
lineStart: LINE_START;
lineEnd: LINE_END;
character: CHARACTER;

NEGATIVE_CHARACTER_GROUP: '[' '^' ~']'+ ']';
POSITIVE_CHARACTER_GROUP: '[' ~']'+ ']';
DIGIT: '\\' 'd';
ALPHANUMERIC: '\\' 'w';
LINE_START: '^';
LINE_END: '$';
ONE_OR_MORE_QUANTIFIER: '+';
ZERO_OR_ONE_QUANTIFIER: '?';
CHARACTER: .;
