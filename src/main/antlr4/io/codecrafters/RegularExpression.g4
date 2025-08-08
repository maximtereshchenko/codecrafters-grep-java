grammar RegularExpression;

regularExpression: (positiveCharacterGroup | digit | alphanumeric | character) EOF;
positiveCharacterGroup: '[' .+? ']';
digit: '\\' 'd';
alphanumeric: '\\' 'w';
character: .;

LEFT_BRACKET: '[';
RIGHT_BRACKET: ']';
BACKSLASH: '\\';
CHARACTER: .;
