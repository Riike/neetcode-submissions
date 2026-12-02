class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            // int b, a;
            // switch (token) {
            //     case "*":
            //         b = stack.pop();
            //         a = stack.pop();
            //         stack.push(a * b);
            //         break;

            //     case "/":
            //         b = stack.pop();
            //         a = stack.pop();
            //         stack.push(a / b);
            //         break;

            //     case "+":
            //         b = stack.pop();
            //         a = stack.pop();
            //         stack.push(a + b);
            //         break;

            //     case "-":
            //         b = stack.pop();
            //         a = stack.pop();
            //         stack.push(a - b);
            //         break;

            //     default:
            //         stack.push(Integer.parseInt(token));
            // }
            switch (token) {
                case "+", "-", "*", "/":
                    int b = stack.pop();
                    int a = stack.pop();

                    int result = switch (token) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "*" -> a* b;
                        case "/" -> a / b;
                        default -> 0;
                    };

                    stack.push(result);
                    break;

                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
