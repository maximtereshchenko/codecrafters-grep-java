grammar RegularExpression;

regularExpression: (negativeCharacterGroup |
    positiveCharacterGroup |
    digit |
    alphanumeric |
    character)+
    EOF;
negativeCharacterGroup: NEGATIVE_CHARACTER_GROUP;
positiveCharacterGroup: POSITIVE_CHARACTER_GROUP;
digit: DIGIT;
alphanumeric: ALPHANUMERIC;
character: CHARACTER;

NEGATIVE_CHARACTER_GROUP: '[' '^' ~']'+ ']';
POSITIVE_CHARACTER_GROUP: '[' ~']'+ ']';
DIGIT: '\\' 'd';
ALPHANUMERIC: '\\' 'w';
CHARACTER: .;
