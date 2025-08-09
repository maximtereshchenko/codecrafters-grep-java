grammar RegularExpression;

regularExpression: (negativeCharacterGroup |
    positiveCharacterGroup |
    digit |
    alphanumeric |
    lineAnchor |
    character)+
    EOF;
negativeCharacterGroup: NEGATIVE_CHARACTER_GROUP;
positiveCharacterGroup: POSITIVE_CHARACTER_GROUP;
digit: DIGIT;
alphanumeric: ALPHANUMERIC;
lineAnchor: LINE_ANCHOR;
character: CHARACTER;

NEGATIVE_CHARACTER_GROUP: '[' '^' ~']'+ ']';
POSITIVE_CHARACTER_GROUP: '[' ~']'+ ']';
DIGIT: '\\' 'd';
ALPHANUMERIC: '\\' 'w';
LINE_ANCHOR: '^';
CHARACTER: .;
