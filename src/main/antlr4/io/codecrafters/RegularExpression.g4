grammar RegularExpression;

regularExpression: pattern EOF;
pattern: compositePattern alternation?;
compositePattern: repeatedPattern+;
repeatedPattern: basePattern quantifier?;
alternation: PIPE compositePattern alternation?;
basePattern:
    group |
    negativeCharacterGroup |
    positiveCharacterGroup |
    lineStart |
    lineEnd |
    digit |
    alphanumeric |
    backReference |
    anyCharacter |
    character ;
quantifier: ONE_OR_MORE_QUANTIFIER | ZERO_OR_ONE_QUANTIFIER;
group: LEFT_PARENTHESIS pattern RIGHT_PARENTHESIS;
negativeCharacterGroup: NEGATIVE_CHARACTER_GROUP;
positiveCharacterGroup: POSITIVE_CHARACTER_GROUP;
lineStart: LINE_START;
lineEnd: LINE_END;
digit: DIGIT;
alphanumeric: ALPHANUMERIC;
backReference: BACK_REFERENCE;
character: CHARACTER;
anyCharacter: ANY_CHARACTER;

NEGATIVE_CHARACTER_GROUP: '[' '^' ~']'+ ']';
POSITIVE_CHARACTER_GROUP: '[' ~']'+ ']';
DIGIT: '\\' 'd';
ALPHANUMERIC: '\\' 'w';
BACK_REFERENCE: '\\' [0-9]+;
LINE_START: '^';
LINE_END: '$';
LEFT_PARENTHESIS: '(';
RIGHT_PARENTHESIS: ')';
PIPE: '|';
ONE_OR_MORE_QUANTIFIER: '+';
ZERO_OR_ONE_QUANTIFIER: '?';
ANY_CHARACTER: '.';
CHARACTER: .;
