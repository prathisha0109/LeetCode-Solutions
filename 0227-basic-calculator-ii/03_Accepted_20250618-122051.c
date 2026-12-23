int calculate(const char *s) {
    int num = 0, result = 0, lastOperand = 0;
    char operator = '+';

    while (*s) {
        if (isspace(*s)) {
            s++;
            continue;
        }

        if (isdigit(*s)) {
            num = 0;
            while (isdigit(*s)) {
                num = num * 10 + (*s - '0');
                s++;
            }
            s--; // Move back one step for correct parsing

            if (operator == '+') {
                result += num;
                lastOperand = num;
            } else if (operator == '-') {
                result -= num;
                lastOperand = -num;
            } else if (operator == '*') {
                result -= lastOperand;
                lastOperand *= num;
                result += lastOperand;
            } else if (operator == '/') {
                result -= lastOperand;
                lastOperand /= num; // Integer division truncates toward zero
                result += lastOperand;
            }
        } else {
            operator = *s;
        }
        s++;
    }
    return result;
}