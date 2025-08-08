grammar RegularExpressionParser;

regularExpression: character | anyDigit;
character: CHARACTER;
anyDigit: DIGIT_CLASS;

CHARACTER: .;
DIGIT_CLASS: '\\' 'd';
