import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.*;
class LambdaDemoTest {

    // 1
    @Test
    void testStringLengthNormal() {
        assertEquals(5, LambdaRunner.runInt(LambdaDemo.STRING_LENGTH, "Hello"));
    }

    @Test
    void testStringLengthEmpty() {
        assertEquals(0, LambdaRunner.runInt(LambdaDemo.STRING_LENGTH, ""));
    }

    @Test
    void testStringLengthWithSpaces() {
        assertEquals(6, LambdaRunner.runInt(LambdaDemo.STRING_LENGTH, "Hi Bob"));
    }

    @Test
    void testStringLengthUnicode() {
        assertEquals(6, LambdaRunner.runInt(LambdaDemo.STRING_LENGTH, "Привет"));
    }

    @Test
    void testStringLengthNullThrowsException() {
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runInt(LambdaDemo.STRING_LENGTH, null));
    }

    //2
    @Test
    void testFirstCharNormal() {
        assertEquals('H', LambdaRunner.run(LambdaDemo.FIRST_CHAR, "Hello"));
    }

    @Test
    void testFirstCharSingleChar() {
        assertEquals('A', LambdaRunner.run(LambdaDemo.FIRST_CHAR, "A"));
    }

    @Test
    void testFirstCharEmptyReturnsNull() {
        assertNull(LambdaRunner.run(LambdaDemo.FIRST_CHAR, ""));
    }

    @Test
    void testFirstCharNullReturnsNull() {
        assertNull(LambdaRunner.run(LambdaDemo.FIRST_CHAR, null));
    }

    @Test
    void testFirstCharWithSpaces() {
        assertEquals(' ', LambdaRunner.run(LambdaDemo.FIRST_CHAR, " test"));
    }

    // 3
    @Test
    void testNoSpacesTrue() {
        assertTrue(LambdaRunner.runBool(LambdaDemo.NO_SPACES, "HelloWorld"));
    }

    @Test
    void testNoSpacesFalse() {
        assertFalse(LambdaRunner.runBool(LambdaDemo.NO_SPACES, "Hello World"));
    }

    @Test
    void testNoSpacesEmptyString() {
        assertTrue(LambdaRunner.runBool(LambdaDemo.NO_SPACES, ""));
    }

    @Test
    void testNoSpacesOnlySpaces() {
        assertFalse(LambdaRunner.runBool(LambdaDemo.NO_SPACES, "   "));
    }

    @Test
    void testNoSpacesNullThrowsException() {
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runBool(LambdaDemo.NO_SPACES, null));
    }

    //4
    @Test
    void testWordCountByCommaNormal() {
        assertEquals(3, LambdaRunner.runInt(LambdaDemo.WORD_COUNT_BY_COMMA, "apple,banana,orange"));
    }

    @Test
    void testWordCountByCommaSingleWord() {
        assertEquals(1, LambdaRunner.runInt(LambdaDemo.WORD_COUNT_BY_COMMA, "apple"));
    }


    @Test
    void testWordCountByCommaTrailingComma() {
        assertEquals(3, LambdaRunner.runInt(LambdaDemo.WORD_COUNT_BY_COMMA, "a,b,c,"));
    }

    @Test
    void testWordCountByCommaNullThrowsException() {
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runInt(LambdaDemo.WORD_COUNT_BY_COMMA, null));
    }

    //5
    @Test
    void testGetAgeNormal() {
        Human h = new Human("Ivanov", "Ivan", "Ivanovich", 25, Human.Gender.MALE);
        assertEquals(25, LambdaRunner.runInt(LambdaDemo.GET_AGE, h));
    }

    @Test
    void testGetAgeZero() {
        Human h = new Human("Petrov", "Petr", null, 0, Human.Gender.MALE);
        assertEquals(0, LambdaRunner.runInt(LambdaDemo.GET_AGE, h));
    }

    @Test
    void testGetAgeMaxValue() {
        Human h = new Human("Sidorov", "Sidor", null, 150, Human.Gender.FEMALE);
        assertEquals(150, LambdaRunner.runInt(LambdaDemo.GET_AGE, h));
    }

    @Test
    void testGetAgeWithStudent() {
        Student s = new Student("Smith", "John", "Jr", 20, Human.Gender.MALE,
                "MSU", "CS", "AI");
        assertEquals(20, LambdaRunner.runInt(LambdaDemo.GET_AGE, s));
    }

    @Test
    void testGetAgeNullThrowsException() {
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runInt(LambdaDemo.GET_AGE, null));
    }

    //6
    @Test
    void testSameLastNameTrue() {
        Human h1 = new Human("Ivanov", "Ivan", null, 25, Human.Gender.MALE);
        Human h2 = new Human("Ivanov", "Petr", null, 30, Human.Gender.MALE);
        assertTrue(LambdaRunner.runBool(LambdaDemo.SAME_LAST_NAME, h1, h2));
    }

    @Test
    void testSameLastNameFalse() {
        Human h1 = new Human("Ivanov", "Ivan", null, 25, Human.Gender.MALE);
        Human h2 = new Human("Petrov", "Petr", null, 30, Human.Gender.MALE);
        assertFalse(LambdaRunner.runBool(LambdaDemo.SAME_LAST_NAME, h1, h2));
    }

    @Test
    void testSameLastNameWithStudent() {
        Student s1 = new Student("Smith", "John", null, 20, Human.Gender.MALE,
                "MSU", "CS", "AI");
        Student s2 = new Student("Smith", "Jane", null, 22, Human.Gender.FEMALE,
                "MSU", "CS", "ML");
        assertTrue(LambdaRunner.runBool(LambdaDemo.SAME_LAST_NAME, s1, s2));
    }

    @Test
    void testSameLastNameMixedTypes() {
        Human h = new Human("Brown", "Bob", null, 40, Human.Gender.MALE);
        Student s = new Student("Brown", "Alice", null, 21, Human.Gender.FEMALE,
                "MIT", "EE", "Robotics");
        assertTrue(LambdaRunner.runBool(LambdaDemo.SAME_LAST_NAME, h, s));
    }

    @Test
    void testSameLastNameNullThrowsException() {
        Human h = new Human("Ivanov", "Ivan", null, 25, Human.Gender.MALE);
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runBool(LambdaDemo.SAME_LAST_NAME, h, null));
    }

    //7
    @Test
    void testFullNameWithPatronymic() {
        Human h = new Human("Ivanov", "Ivan", "Ivanovich", 25, Human.Gender.MALE);
        assertEquals("Ivanov Ivan Ivanovich", LambdaRunner.run(LambdaDemo.FULL_NAME, h));
    }

    @Test
    void testFullNameWithoutPatronymic() {
        Human h = new Human("Petrova", "Anna", null, 30, Human.Gender.FEMALE);
        assertEquals("Petrova Anna", LambdaRunner.run(LambdaDemo.FULL_NAME, h));
    }

    @Test
    void testFullNameWithEmptyPatronymic() {
        Human h = new Human("Sidorov", "Sidor", "", 40, Human.Gender.MALE);
        assertEquals("Sidorov Sidor", LambdaRunner.run(LambdaDemo.FULL_NAME, h));
    }

    @Test
    void testFullNameWithStudent() {
        Student s = new Student("Smith", "John", "James", 20, Human.Gender.MALE,
                "MSU", "CS", "AI");
        assertEquals("Smith John James", LambdaRunner.run(LambdaDemo.FULL_NAME, s));
    }

    @Test
    void testFullNameNullThrowsException() {
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.run(LambdaDemo.FULL_NAME, null));
    }

    //8
    @Test
    void testIncreaseAgeNormal() {
        Human h = new Human("Ivanov", "Ivan", null, 25, Human.Gender.MALE);
        Human older = LambdaRunner.runUnary(LambdaDemo.INCREASE_AGE, h);
        assertEquals(26, older.getAge());
        assertEquals(25, h.getAge()); // original unchanged
    }

    @Test
    void testIncreaseAgeZero() {
        Human h = new Human("Petrov", "Petr", null, 0, Human.Gender.MALE);
        Human older = LambdaRunner.runUnary(LambdaDemo.INCREASE_AGE, h);
        assertEquals(1, older.getAge());
    }

    @Test
    void testIncreaseAgeWithStudent() {
        Student s = new Student("Smith", "John", null, 20, Human.Gender.MALE,
                "MSU", "CS", "AI");
        Human older = LambdaRunner.runUnary(LambdaDemo.INCREASE_AGE, s);
        assertEquals(21, older.getAge());
        assertTrue(older instanceof Human);
    }

    @Test
    void testIncreaseAgeMaxIntMinusOne() {
        Human h = new Human("Sidorov", "Sidor", null, Integer.MAX_VALUE - 1, Human.Gender.MALE);
        Human older = LambdaRunner.runUnary(LambdaDemo.INCREASE_AGE, h);
        assertEquals(Integer.MAX_VALUE, older.getAge());
    }

    @Test
    void testIncreaseAgeNullThrowsException() {
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runUnary(LambdaDemo.INCREASE_AGE, null));
    }

    //9
    @Test
    void testAllYoungerThanTrue() {
        Human h1 = new Human("A", "A", null, 10, Human.Gender.MALE);
        Human h2 = new Human("B", "B", null, 15, Human.Gender.FEMALE);
        Human h3 = new Human("C", "C", null, 20, Human.Gender.MALE);
        assertTrue(LambdaRunner.runTriPredicate(LambdaDemo.ALL_YOUNGER_THAN, h1, h2, h3, 25));
    }

    @Test
    void testAllYoungerThanFalse() {
        Human h1 = new Human("A", "A", null, 10, Human.Gender.MALE);
        Human h2 = new Human("B", "B", null, 30, Human.Gender.FEMALE);
        Human h3 = new Human("C", "C", null, 20, Human.Gender.MALE);
        assertFalse(LambdaRunner.runTriPredicate(LambdaDemo.ALL_YOUNGER_THAN, h1, h2, h3, 25));
    }

    @Test
    void testAllYoungerThanBoundaryEqual() {
        Human h1 = new Human("A", "A", null, 25, Human.Gender.MALE);
        Human h2 = new Human("B", "B", null, 20, Human.Gender.FEMALE);
        Human h3 = new Human("C", "C", null, 15, Human.Gender.MALE);
        assertFalse(LambdaRunner.runTriPredicate(LambdaDemo.ALL_YOUNGER_THAN, h1, h2, h3, 25));
    }

    @Test
    void testAllYoungerThanWithStudents() {
        Student s1 = new Student("A", "A", null, 18, Human.Gender.MALE, "U1", "F1", "S1");
        Student s2 = new Student("B", "B", null, 19, Human.Gender.FEMALE, "U2", "F2", "S2");
        Student s3 = new Student("C", "C", null, 20, Human.Gender.MALE, "U3", "F3", "S3");
        assertTrue(LambdaRunner.runTriPredicate(LambdaDemo.ALL_YOUNGER_THAN, s1, s2, s3, 21));
    }

    @Test
    void testAllYoungerThanNullThrowsException() {
        Human h1 = new Human("A", "A", null, 10, Human.Gender.MALE);
        Human h2 = new Human("B", "B", null, 15, Human.Gender.FEMALE);
        assertThrows(NullPointerException.class,
                () -> LambdaRunner.runTriPredicate(LambdaDemo.ALL_YOUNGER_THAN, h1, h2, null, 20));
    }
}