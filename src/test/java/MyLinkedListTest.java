import com.innowise.linkedlist.MyLinkedList;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MyLinkedListTest {

    @Test
    void size_shouldReturnZeroWhenListIsEmpty() {
        MyLinkedList<String> list = new MyLinkedList<>();
        assertEquals(0, list.size());
    }

    @Test
    void addFirst_shouldAddElementToBeginningAndUpdateSize() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addFirst(10);

        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
        assertEquals(1, list.size());
    }

    @Test
    void addLast_shouldAddElementToEndAndUpdateSize() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(10);

        assertEquals(10, list.getLast());
        assertEquals(10, list.getFirst());
        assertEquals(1, list.size());
    }

    @Test
    void add_shouldInsertElementInTheMiddle() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("C");

        list.add(1, "B");

        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void add_shouldInsertElementToEndWhenIndexEqualsSize() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");

        list.add(list.size(), "C");

        assertEquals(3, list.size());
        assertEquals("C", list.getLast());
        assertEquals("A", list.getFirst());
        assertEquals("C", list.get(2));
    }

    @Test
    void add_shouldThrowExceptionForInvalidIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(1, "X"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, "X"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(list.size() + 1, "X"));
    }

    @Test
    void getFirst_shouldThrowExceptionWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, () -> list.getFirst());
    }

    @Test
    void getLast_shouldThrowExceptionWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, () -> list.getLast());
    }

    @Test
    void get_shouldReturnElementAtIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");

        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    @Test
    void get_shouldThrowExceptionForInvalidIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
    }

    @Test
    void removeFirst_shouldThrowExceptionWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, () -> list.removeFirst());
    }

    @Test
    void removeFirst_shouldRemoveFirstElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        int removed = list.removeFirst();

        assertEquals(1, removed);
        assertEquals(2, list.getFirst());
        assertEquals(2, list.size());
    }

    @Test
    void removeLast_shouldThrowExceptionWhenListIsEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThrows(NoSuchElementException.class, () -> list.removeLast());
    }

    @Test
    void removeLast_shouldRemoveLastElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        int removed = list.removeLast();

        assertEquals(3, removed);
        assertEquals(2, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void remove_shouldRemoveElementFromTheMiddle() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        list.addLast("D");

        String removed = list.remove(2);

        assertEquals("C", removed);
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("D", list.get(2));
    }

    @Test
    void remove_shouldRemoveAtZeroIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        String removed = list.remove(0);

        assertEquals("A", removed);
        assertEquals(2, list.size());
        assertEquals("B", list.getFirst());
        assertEquals("C", list.getLast());
        assertEquals("B", list.get(0));
    }

    @Test
    void remove_shouldRemoveAtLastIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        String removed = list.remove(list.size() - 1);

        assertEquals("C", removed);
        assertEquals(2, list.size());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
        assertEquals("B", list.get(1));
    }

    @Test
    void remove_shouldThrowExceptionForInvalidIndex() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");

        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(10));
    }

    @Test
    void removeFirst_shouldMakeListEmptyWhenSingleElement() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("X");

        assertEquals("X", list.removeFirst());
        assertEquals(0, list.size());
        assertThrows(NoSuchElementException.class, () -> list.getFirst());
        assertThrows(NoSuchElementException.class, () -> list.getLast());
    }

    @Test
    void removeLast_shouldMakeListEmptyWhenSingleElement() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("X");

        assertEquals("X", list.removeLast());
        assertEquals(0, list.size());
        assertThrows(NoSuchElementException.class, () -> list.getFirst());
        assertThrows(NoSuchElementException.class, () -> list.getLast());
    }

    @Test
    void toString_shouldReturnEmptyBracketsWhenEmpty() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertEquals("[]", list.toString());
    }

    @Test
    void toString_shouldReturnElementsInOrder() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        assertEquals("[A, B, C]", list.toString());
    }
}
