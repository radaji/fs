// Example 1: Handling built-in exceptions
class Example1 {
    public static void main(String[] args) {
        // ArithmeticException example
        try {
            int a = 10, b = 0;
            int c = a / b; // Will throw ArithmeticException
            System.out.println("Result: " + c);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("This block always runs.");
        }

        // ArrayIndexOutOfBoundsException example
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]); // Invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of range.");
        }
    }
}

// Example 2: User-defined exception
class MyException extends Exception {
    public MyException() {
        System.out.println("This is a user-defined exception.");
    }
}

class Class4 {
    public static void main(String[] args) {
        int a = 20, b = 10;

        if (a > b) {
            try {
                throw new MyException(); // Throw custom exception
            } catch (Exception e) {
                System.out.println("Exception handled.");
            } finally {
                System.out.println("Validation complete.");
            }
        }
    }
}
