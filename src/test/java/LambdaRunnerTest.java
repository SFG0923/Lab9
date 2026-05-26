import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.*;
class LambdaRunnerTest {

    // Тесты для run (Supplier)
    @Test
    void testRunSupplierNormal() {
        String result = LambdaRunner.run(() -> "Hello");
        assertEquals("Hello", result);
    }

    @Test
    void testRunSupplierInteger() {
        Integer result = LambdaRunner.run(() -> 42);
        assertEquals(42, result);
    }

    @Test
    void testRunSupplierDouble() {
        Double result = LambdaRunner.run(() -> Math.PI);
        assertEquals(3.141592653589793, result);
    }

    @Test
    void testRunSupplierBoolean() {
        Boolean result = LambdaRunner.run(() -> true);
        assertTrue(result);
    }

    @Test
    void testRunSupplierNullLambdaThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> LambdaRunner.run(null));
    }

    // Тесты для run (Function)
    @Test
    void testRunFunctionNormal() {
        String result = LambdaRunner.run(s -> s.toUpperCase(), "hello");
        assertEquals("HELLO", result);
    }

    @Test
    void testRunFunctionIntegerToString() {
        String result = LambdaRunner.run(i -> "Number: " + i, 10);
        assertEquals("Number: 10", result);
    }

    @Test
    void testRunFunctionMultiply() {
        Integer result = LambdaRunner.run(x -> x * x, 5);
        assertEquals(25, result);
    }

    @Test
    void testRunFunctionNullParam() {
        String result = LambdaRunner.run(s -> s == null ? "null" : s, null).toString();
        assertEquals("null", result);
    }

    @Test
    void testRunFunctionNullLambdaThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> LambdaRunner.run(null, "test"));
    }

    // Тесты для runInt
    @Test
    void testRunIntNormal() {
        int result = LambdaRunner.runInt(s -> s.length(), "Java");
        assertEquals(4, result);
    }

    @Test
    void testRunIntZero() {
        int result = LambdaRunner.runInt(s -> s.length(), "");
        assertEquals(0, result);
    }

    @Test
    void testRunIntNegative() {
        int result = LambdaRunner.runInt(n -> n, -5);
        assertEquals(-5, result);
    }

    @Test
    void testRunIntLargeValue() {
        int result = LambdaRunner.runInt(n -> n * 2, 1000000);
        assertEquals(2000000, result);
    }

    @Test
    void testRunIntNullLambdaThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> LambdaRunner.runInt(null, "test"));
    }

    // Тесты для runBool (Predicate)
    @Test
    void testRunBoolPredicateTrue() {
        boolean result = LambdaRunner.runBool(s -> s.length() > 3, "Hello");
        assertTrue(result);
    }

    @Test
    void testRunBoolPredicateFalse() {
        boolean result = LambdaRunner.runBool(s -> s.length() > 10, "Hello");
        assertFalse(result);
    }

    @Test
    void testRunBoolPredicateEmpty() {
        boolean result = LambdaRunner.runBool(s -> s.isEmpty(), "");
        assertTrue(result);
    }

    @Test
    void testRunBoolPredicateNull() {
        boolean result = LambdaRunner.runBool(s -> s == null, null);
        assertTrue(result);
    }

    @Test
    void testRunBoolPredicateNullLambdaThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> LambdaRunner.runBool(null, "test"));
    }

    // Тесты для runBool (BiPredicate)
    @Test
    void testRunBoolBiPredicateTrue() {
        boolean result = LambdaRunner.runBool((a, b) -> a.equals(b), "test", "test");
        assertTrue(result);
    }

    @Test
    void testRunBoolBiPredicateFalse() {
        boolean result = LambdaRunner.runBool((a, b) -> a > b, 5, 10);
        assertFalse(result);
    }

    @Test
    void testRunBoolBiPredicateBothNull() {
        boolean result = LambdaRunner.runBool((a, b) -> a == null && b == null, null, null);
        assertTrue(result);
    }

    @Test
    void testRunBoolBiPredicateOneNull() {
        boolean result = LambdaRunner.runBool((a, b) -> a == null, null, "test");
        assertTrue(result);
    }

    @Test
    void testRunBoolBiPredicateNullLambdaThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> LambdaRunner.runBool(null, 1, 2));
    }
}