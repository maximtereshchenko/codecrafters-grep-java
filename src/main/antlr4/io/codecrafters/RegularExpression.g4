grammar RegularExpression;

regularExpression: (negativeCharacterGroup |
    positiveCharacterGroup |
    digit |
    alphanumeric |
    lineStart |
    lineEnd |
    character)+
    EOF;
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
CHARACTER: .;
