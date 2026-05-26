import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.example.*;
class StreamApiDemoTest {

    //1
    @Test
    void testRemoveNullsMixed() {
        List<String> list = Arrays.asList("a", null, "b", null, "c");
        List<?> result = StreamApiDemo.REMOVE_NULLS.apply(list);
        assertEquals(Arrays.asList("a", "b", "c"), result);
    }

    @Test
    void testRemoveNullsNoNulls() {
        List<Integer> list = Arrays.asList(1, 2, 3);
        List<?> result = StreamApiDemo.REMOVE_NULLS.apply(list);
        assertEquals(Arrays.asList(1, 2, 3), result);
    }

    @Test
    void testRemoveNullsAllNulls() {
        List<String> list = Arrays.asList(null, null, null);
        List<?> result = StreamApiDemo.REMOVE_NULLS.apply(list);
        assertTrue(result.isEmpty());
    }

    @Test
    void testRemoveNullsEmptyList() {
        List<String> list = new ArrayList<>();
        List<?> result = StreamApiDemo.REMOVE_NULLS.apply(list);
        assertTrue(result.isEmpty());
    }

    @Test
    void testRemoveNullsNullListThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.REMOVE_NULLS.apply(null));
    }

    //2
    @Test
    void testCountPositiveMixed() {
        Set<Integer> set = new HashSet<>(Arrays.asList(-5, -1, 0, 3, 7, 10));
        Long result = StreamApiDemo.COUNT_POSITIVE.apply(set);
        assertEquals(3L, result);
    }

    @Test
    void testCountPositiveAllPositive() {
        Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Long result = StreamApiDemo.COUNT_POSITIVE.apply(set);
        assertEquals(5L, result);
    }

    @Test
    void testCountPositiveAllNonPositive() {
        Set<Integer> set = new HashSet<>(Arrays.asList(-10, -5, 0, -1));
        Long result = StreamApiDemo.COUNT_POSITIVE.apply(set);
        assertEquals(0L, result);
    }

    @Test
    void testCountPositiveEmptySet() {
        Set<Integer> set = new HashSet<>();
        Long result = StreamApiDemo.COUNT_POSITIVE.apply(set);
        assertEquals(0L, result);
    }

    @Test
    void testCountPositiveNullSetThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.COUNT_POSITIVE.apply(null));
    }

    //3
    @Test
    void testLastThreeNormal() {
        List<String> list = Arrays.asList("a", "b", "c", "d", "e");
        List<?> result = StreamApiDemo.LAST_THREE.apply(list);
        assertEquals(Arrays.asList("c", "d", "e"), result);
    }

    @Test
    void testLastThreeExactlyThree() {
        List<Integer> list = Arrays.asList(1, 2, 3);
        List<?> result = StreamApiDemo.LAST_THREE.apply(list);
        assertEquals(Arrays.asList(1, 2, 3), result);
    }

    @Test
    void testLastThreeLessThanThree() {
        List<String> list = Arrays.asList("a", "b");
        List<?> result = StreamApiDemo.LAST_THREE.apply(list);
        assertEquals(Arrays.asList("a", "b"), result);
    }

    @Test
    void testLastThreeEmptyList() {
        List<String> list = new ArrayList<>();
        List<?> result = StreamApiDemo.LAST_THREE.apply(list);
        assertTrue(result.isEmpty());
    }

    @Test
    void testLastThreeNullListThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> StreamApiDemo.LAST_THREE.apply(null));
    }

    //4
    @Test
    void testFirstEvenNormal() {
        List<Integer> list = Arrays.asList(1, 3, 5, 6, 7, 8);
        Integer result = StreamApiDemo.FIRST_EVEN.apply(list);
        assertEquals(6, result);
    }

    @Test
    void testFirstEvenAtBeginning() {
        List<Integer> list = Arrays.asList(2, 4, 6);
        Integer result = StreamApiDemo.FIRST_EVEN.apply(list);
        assertEquals(2, result);
    }

    @Test
    void testFirstEvenNoEvenNumbers() {
        List<Integer> list = Arrays.asList(1, 3, 5, 7);
        Integer result = StreamApiDemo.FIRST_EVEN.apply(list);
        assertNull(result);
    }

    @Test
    void testFirstEvenEmptyList() {
        List<Integer> list = new ArrayList<>();
        Integer result = StreamApiDemo.FIRST_EVEN.apply(list);
        assertNull(result);
    }

    @Test
    void testFirstEvenNullListThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.FIRST_EVEN.apply(null));
    }

    //5
    @Test
    void testSquaresNoDuplicatesNormal() {
        int[] array = {1, 2, 3, 4};
        List<Integer> result = StreamApiDemo.SQUARES_NO_DUPLICATES.apply(array);
        assertEquals(Arrays.asList(1, 4, 9, 16), result);
    }

    @Test
    void testSquaresNoDuplicatesWithDuplicates() {
        int[] array = {1, 2, -2, 3, 3, 4};
        List<Integer> result = StreamApiDemo.SQUARES_NO_DUPLICATES.apply(array);
        assertEquals(Arrays.asList(1, 4, 9, 16), result);
    }

    @Test
    void testSquaresNoDuplicatesWithNegative() {
        int[] array = {-3, -2, -1, 0, 1, 2, 3};
        List<Integer> result = StreamApiDemo.SQUARES_NO_DUPLICATES.apply(array);
        assertEquals(Arrays.asList(9, 4, 1, 0), result);
    }

    @Test
    void testSquaresNoDuplicatesEmptyArray() {
        int[] array = {};
        List<Integer> result = StreamApiDemo.SQUARES_NO_DUPLICATES.apply(array);
        assertTrue(result.isEmpty());
    }

    @Test
    void testSquaresNoDuplicatesNullArrayThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.SQUARES_NO_DUPLICATES.apply(null));
    }

    //6
    @Test
    void testNonEmptySortedNormal() {
        List<String> list = Arrays.asList("banana", "", "apple", "  ", "cherry");
        List<String> result = StreamApiDemo.NON_EMPTY_SORTED.apply(list);
        assertEquals(Arrays.asList("apple", "banana", "cherry"), result);
    }

    @Test
    void testNonEmptySortedAllNonEmpty() {
        List<String> list = Arrays.asList("zebra", "apple", "mango");
        List<String> result = StreamApiDemo.NON_EMPTY_SORTED.apply(list);
        assertEquals(Arrays.asList("apple", "mango", "zebra"), result);
    }

    @Test
    void testNonEmptySortedAllEmpty() {
        List<String> list = Arrays.asList("", "  ", null, "");
        List<String> result = StreamApiDemo.NON_EMPTY_SORTED.apply(list);
        assertTrue(result.isEmpty());
    }

    @Test
    void testNonEmptySortedWithNulls() {
        List<String> list = Arrays.asList("c", null, "a", null, "b");
        List<String> result = StreamApiDemo.NON_EMPTY_SORTED.apply(list);
        assertEquals(Arrays.asList("a", "b", "c"), result);
    }

    @Test
    void testNonEmptySortedNullListThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.NON_EMPTY_SORTED.apply(null));
    }

    //7
    @Test
    void testSetToDescListNormal() {
        Set<String> set = new HashSet<>(Arrays.asList("apple", "banana", "cherry"));
        List<String> result = StreamApiDemo.SET_TO_DESC_LIST.apply(set);
        assertEquals(Arrays.asList("cherry", "banana", "apple"), result);
    }

    @Test
    void testSetToDescListWithNumbers() {
        Set<String> set = new HashSet<>(Arrays.asList("1", "10", "2", "20"));
        List<String> result = StreamApiDemo.SET_TO_DESC_LIST.apply(set);
        assertEquals(Arrays.asList("20", "2", "10", "1"), result);
    }

    @Test
    void testSetToDescListEmptySet() {
        Set<String> set = new HashSet<>();
        List<String> result = StreamApiDemo.SET_TO_DESC_LIST.apply(set);
        assertTrue(result.isEmpty());
    }

    @Test
    void testSetToDescListSingleElement() {
        Set<String> set = new HashSet<>(Collections.singletonList("hello"));
        List<String> result = StreamApiDemo.SET_TO_DESC_LIST.apply(set);
        assertEquals(Collections.singletonList("hello"), result);
    }

    @Test
    void testSetToDescListNullSetThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.SET_TO_DESC_LIST.apply(null));
    }

    //8
    @Test
    void testSumOfSquaresNormal() {
        Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3));
        Integer result = StreamApiDemo.SUM_OF_SQUARES.apply(set);
        assertEquals(14, result);
    }

    @Test
    void testSumOfSquaresWithNegative() {
        Set<Integer> set = new HashSet<>(Arrays.asList(-2, -1, 0, 1, 2));
        Integer result = StreamApiDemo.SUM_OF_SQUARES.apply(set);
        assertEquals(10, result);
    }

    @Test
    void testSumOfSquaresSingleElement() {
        Set<Integer> set = new HashSet<>(Collections.singletonList(5));
        Integer result = StreamApiDemo.SUM_OF_SQUARES.apply(set);
        assertEquals(25, result);
    }

    @Test
    void testSumOfSquaresEmptySet() {
        Set<Integer> set = new HashSet<>();
        Integer result = StreamApiDemo.SUM_OF_SQUARES.apply(set);
        assertEquals(0, result);
    }

    @Test
    void testSumOfSquaresNullSetThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.SUM_OF_SQUARES.apply(null));
    }

    //9
    @Test
    void testMaxAgeNormal() {
        Collection<Human> people = Arrays.asList(
                new Human("A", "A", null, 25, Human.Gender.MALE),
                new Human("B", "B", null, 30, Human.Gender.FEMALE),
                new Human("C", "C", null, 20, Human.Gender.MALE)
        );
        Optional<Integer> result = StreamApiDemo.MAX_AGE.apply(people);
        assertEquals(Optional.of(30), result);
    }

    @Test
    void testMaxAgeAllSame() {
        Collection<Human> people = Arrays.asList(
                new Human("A", "A", null, 25, Human.Gender.MALE),
                new Human("B", "B", null, 25, Human.Gender.FEMALE)
        );
        Optional<Integer> result = StreamApiDemo.MAX_AGE.apply(people);
        assertEquals(Optional.of(25), result);
    }

    @Test
    void testMaxAgeWithStudents() {
        Collection<Human> people = Arrays.asList(
                new Student("S1", "S1", null, 20, Human.Gender.MALE, "U1", "F1", "Sp1"),
                new Student("S2", "S2", null, 22, Human.Gender.FEMALE, "U2", "F2", "Sp2")
        );
        Optional<Integer> result = StreamApiDemo.MAX_AGE.apply(people);
        assertEquals(Optional.of(22), result);
    }

    @Test
    void testMaxAgeEmptyCollection() {
        Collection<Human> people = new ArrayList<>();
        Optional<Integer> result = StreamApiDemo.MAX_AGE.apply(people);
        assertEquals(Optional.empty(), result);
    }

    @Test
    void testMaxAgeNullCollectionThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.MAX_AGE.apply(null));
    }

    // 10
    @Test
    void testSortByGenderThenAgeNormal() {
        Collection<Human> people = Arrays.asList(
                new Human("A", "A", null, 30, Human.Gender.FEMALE),
                new Human("B", "B", null, 25, Human.Gender.MALE),
                new Human("C", "C", null, 20, Human.Gender.MALE),
                new Human("D", "D", null, 35, Human.Gender.FEMALE)
        );
        List<Human> result = StreamApiDemo.SORT_BY_GENDER_THEN_AGE.apply(people);
        assertEquals(Human.Gender.MALE, result.get(0).getGender());
        assertEquals(20, result.get(0).getAge());
        assertEquals(Human.Gender.MALE, result.get(1).getGender());
        assertEquals(25, result.get(1).getAge());
        assertEquals(Human.Gender.FEMALE, result.get(2).getGender());
        assertEquals(30, result.get(2).getAge());
        assertEquals(Human.Gender.FEMALE, result.get(3).getGender());
        assertEquals(35, result.get(3).getAge());
    }

    @Test
    void testSortByGenderThenAgeAllMale() {
        Collection<Human> people = Arrays.asList(
                new Human("C", "C", null, 30, Human.Gender.MALE),
                new Human("A", "A", null, 20, Human.Gender.MALE),
                new Human("B", "B", null, 25, Human.Gender.MALE)
        );
        List<Human> result = StreamApiDemo.SORT_BY_GENDER_THEN_AGE.apply(people);
        assertEquals(20, result.get(0).getAge());
        assertEquals(25, result.get(1).getAge());
        assertEquals(30, result.get(2).getAge());
    }

    @Test
    void testSortByGenderThenAgeAllFemale() {
        Collection<Human> people = Arrays.asList(
                new Human("C", "C", null, 30, Human.Gender.FEMALE),
                new Human("A", "A", null, 20, Human.Gender.FEMALE),
                new Human("B", "B", null, 25, Human.Gender.FEMALE)
        );
        List<Human> result = StreamApiDemo.SORT_BY_GENDER_THEN_AGE.apply(people);
        assertEquals(20, result.get(0).getAge());
        assertEquals(25, result.get(1).getAge());
        assertEquals(30, result.get(2).getAge());
    }

    @Test
    void testSortByGenderThenAgeEmptyCollection() {
        Collection<Human> people = new ArrayList<>();
        List<Human> result = StreamApiDemo.SORT_BY_GENDER_THEN_AGE.apply(people);
        assertTrue(result.isEmpty());
    }

    @Test
    void testSortByGenderThenAgeNullCollectionThrowsException() {
        assertThrows(NullPointerException.class,
                () -> StreamApiDemo.SORT_BY_GENDER_THEN_AGE.apply(null));
    }
}