int calculate(char* s) {
    int* stack = (int*)malloc(sizeof(int) * (strlen(s) / 2 + 1));
    int top = 0; // stack pointer
    int sign = 1; // sign of the current number
    int num = 0; // current number
    int result = 0; // final result

    for (int i = 0; s[i]; i++) {
        char c = s[i];

        if (isdigit(c)) {
            num = 10 * num + (c - '0');
        } else if (c == '+') {
            result += sign * num;
            num = 0;
            sign = 1;
        } else if (c == '-') {
            result += sign * num;
            num = 0;
            sign = -1;
        } else if (c == '(') {
            // push result and sign into stack, then reset them
            stack[top++] = result;
            stack[top++] = sign;
            result = 0;
            sign = 1;
        } else if (c == ')') {
            // calculate result of the expression in parentheses,
            // then multiply it with sign before the parentheses
            result += sign * num;
            num = 0;
            result *= stack[--top]; // multiply with sign before the parentheses
            result += stack[--top]; // add result before the parentheses
        }
    }
    // add the last number
    if (num != 0) {
        result += sign * num;
    }
    free(stack);
    return result;
}