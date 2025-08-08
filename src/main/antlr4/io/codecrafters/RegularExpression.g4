grammar RegularExpression;

regularExpression: character | anyDigit | alphanumeric;
character: CHARACTER;
anyDigit: DIGIT_CLASS;
alphanumeric: ALPHANUMERIC_CLASS;

CHARACTER: .;
DIGIT_CLASS: '\\' 'd';
ALPHANUMERIC_CLASS: '\\' 'w';
