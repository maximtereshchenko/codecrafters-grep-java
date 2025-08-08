grammar RegularExpression;

regularExpression: (negativeCharacterGroup | positiveCharacterGroup | digit | alphanumeric | character) EOF;
negativeCharacterGroup: '[' '^' .+? ']';
positiveCharacterGroup: '[' .+? ']';
digit: '\\' 'd';
alphanumeric: '\\' 'w';
character: .;

LEFT_BRACKET: '[';
RIGHT_BRACKET: ']';
CARET: '^';
BACKSLASH: '\\';
CHARACTER: .;
