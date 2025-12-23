package tests;
import static org.junit.Assert.*;
import org.junit.Test;
import listClasses.BasicLinkedList;
import listClasses.SortedLinkedList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Iterator;

public class StudentTests {
    
    @Test
    public void testEmptyList() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        assertEquals(0, list.getSize());
        assertNull(list.getFirst());
        assertNull(list.getLast());
        assertNull(list.retrieveFirstElement());
        assertNull(list.retrieveLastElement());
    }
    
    @Test
    public void testSingleElement() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(5);
        assertEquals(1, list.getSize());
        assertEquals((Integer)5, list.getFirst());
        assertEquals((Integer)5, list.getLast());
        
        Integer retrieved = list.retrieveFirstElement();
        assertEquals((Integer)5, retrieved);
        assertEquals(0, list.getSize());
        assertNull(list.getFirst());
        assertNull(list.getLast());
    }
    
    @Test
    public void testAddToFrontAndEnd() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToFront("middle");
        list.addToFront("first");
        list.addToEnd("last");
        
        assertEquals(3, list.getSize());
        assertEquals("first", list.getFirst());
        assertEquals("last", list.getLast());
    }
    
    @Test
    public void testRemoveAllInstances() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToEnd("a").addToEnd("b").addToEnd("a").addToEnd("c").addToEnd("a");
        
        list.remove("a", String::compareTo);
        assertEquals(2, list.getSize());
        assertEquals("b", list.getFirst());
        assertEquals("c", list.getLast());
    }
    
    @Test
    public void testRemoveFirstElement() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(1).addToEnd(2).addToEnd(3);
        
        list.remove(1, Integer::compareTo);
        assertEquals(2, list.getSize());
        assertEquals((Integer)2, list.getFirst());
        assertEquals((Integer)3, list.getLast());
    }
    
    @Test
    public void testRemoveLastElement() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(1).addToEnd(2).addToEnd(3);
        
        list.remove(3, Integer::compareTo);
        assertEquals(2, list.getSize());
        assertEquals((Integer)1, list.getFirst());
        assertEquals((Integer)2, list.getLast());
    }
    
    @Test
    public void testRemoveAllElements() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToEnd("x").addToEnd("x").addToEnd("x");
        
        list.remove("x", String::compareTo);
        assertEquals(0, list.getSize());
        assertNull(list.getFirst());
        assertNull(list.getLast());
    }
    
    @Test
    public void testRemoveNonExistent() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(1).addToEnd(2).addToEnd(3);
        
        list.remove(99, Integer::compareTo);
        assertEquals(3, list.getSize());
        assertEquals((Integer)1, list.getFirst());
        assertEquals((Integer)3, list.getLast());
    }
    
    @Test
    public void testIterator() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToEnd("a").addToEnd("b").addToEnd("c");
        
        StringBuilder result = new StringBuilder();
        for (String s : list) {
            result.append(s);
        }
        assertEquals("abc", result.toString());
    }
    
    @Test
    public void testIteratorEmpty() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        
        int count = 0;
        for (Integer i : list) {
            count++;
        }
        assertEquals(0, count);
    }
    
    @Test
    public void testGetReverseArrayList() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(1).addToEnd(2).addToEnd(3);
        
        ArrayList<Integer> reversed = list.getReverseArrayList();
        assertEquals(3, reversed.size());
        assertEquals((Integer)3, reversed.get(0));
        assertEquals((Integer)2, reversed.get(1));
        assertEquals((Integer)1, reversed.get(2));
        
        assertEquals(3, list.getSize());
    }
    
    @Test
    public void testGetReverseArrayListEmpty() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        ArrayList<String> reversed = list.getReverseArrayList();
        assertEquals(0, reversed.size());
    }
    
    @Test
    public void testGetReverseList() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(10).addToEnd(20).addToEnd(30);
        
        BasicLinkedList<Integer> reversed = list.getReverseList();
        assertEquals(3, reversed.getSize());
        assertEquals((Integer)30, reversed.getFirst());
        assertEquals((Integer)10, reversed.getLast());
        
        assertEquals(3, list.getSize());
    }
    
    @Test
    public void testGetReverseListEmpty() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        BasicLinkedList<String> reversed = list.getReverseList();
        assertEquals(0, reversed.getSize());
        assertNull(reversed.getFirst());
        assertNull(reversed.getLast());
    }
    
    @Test
    public void testMethodChaining() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        BasicLinkedList<String> result = list.addToEnd("a").addToFront("b").addToEnd("c");
        
        assertEquals(list, result);
        assertEquals(3, list.getSize());
        assertEquals("b", list.getFirst());
        assertEquals("c", list.getLast());
    }
    
    private Comparator<Integer> intComp = Integer::compareTo;
    private Comparator<String> strComp = String::compareTo;

    @Test
    public void testEmptySortedList() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        assertEquals(0, list.getSize());
    }

    @Test
    public void testAddSingleElement() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.add(5);
        assertEquals(1, list.getSize());
        assertEquals((Integer)5, list.getFirst());
        assertEquals((Integer)5, list.getLast());
    }

    @Test
    public void testAddMultipleInOrder() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.add(1);
        list.add(2);
        list.add(3);
        assertEquals(3, list.getSize());
        assertEquals((Integer)1, list.getFirst());
        assertEquals((Integer)3, list.getLast());
    }

    @Test
    public void testAddMultipleOutOfOrder() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.add(10);
        list.add(5);
        list.add(7);
        list.add(1);
        list.add(20);
        StringBuilder sb = new StringBuilder();
        for (Integer i : list) sb.append(i).append(" ");
        assertEquals("1 5 7 10 20 ", sb.toString());
    }

    @Test
    public void testAddDuplicateValues() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.add(10);
        list.add(10);
        list.add(5);
        list.add(15);
        list.add(10);

        //order: [5, 10, 10, 10, 15]
        StringBuilder sb = new StringBuilder();
        for (Integer i : list) sb.append(i).append(" ");
        assertEquals("5 10 10 10 15 ", sb.toString());
        assertEquals(5, list.getSize());
    }

    @Test
    public void testRemoveExistingElement() {
        SortedLinkedList<String> list = new SortedLinkedList<>(strComp);
        list.add("apple");
        list.add("banana");
        list.add("cherry");

        list.remove("banana");

        //leave ["apple", "cherry"]
        StringBuilder sb = new StringBuilder();
        for (String s : list) sb.append(s).append(" ");
        assertEquals("apple cherry ", sb.toString());
        assertEquals(2, list.getSize());
    }

    @Test
    public void testRemoveNonExistentElement() {
        SortedLinkedList<String> list = new SortedLinkedList<>(strComp);
        list.add("alpha");
        list.add("beta");
        list.add("gamma");

        list.remove("delta");
        assertEquals(3, list.getSize());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testAddToFrontThrowsException() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.addToFront(5);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testAddToEndThrowsException() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.addToEnd(10);
    }

    @Test
    public void testSortedOrderAfterRemovalsAndAdds() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>(intComp);
        list.add(50);
        list.add(20);
        list.add(40);
        list.add(30);
        list.add(10);

        list.remove(30);
        list.add(25);
        list.add(35);

        StringBuilder sb = new StringBuilder();
        for (Integer i : list) sb.append(i).append(" ");
        assertEquals("10 20 25 35 40 50 ", sb.toString());
    }
    
    @Test
    public void testRemoveAllElementsFromList() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(5).addToEnd(5).addToEnd(5);
        
        list.remove(5, Integer::compareTo);
        
        assertEquals(0, list.getSize());
        assertNull(list.getFirst());
        assertNull(list.getLast());
        assertNull(list.retrieveFirstElement());
        assertNull(list.retrieveLastElement());
    }

    @Test
    public void testRemoveFromSingleElementList() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(10);
        
        list.remove(10, Integer::compareTo);
        
        assertEquals(0, list.getSize());
        assertNull(list.getFirst());
        assertNull(list.getLast());
    }

    @Test
    public void testRemoveConsecutiveElements() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToEnd("a").addToEnd("b").addToEnd("b").addToEnd("b").addToEnd("c");
        
        list.remove("b", String::compareTo);
        
        assertEquals(2, list.getSize());
        assertEquals("a", list.getFirst());
        assertEquals("c", list.getLast());
    }

    @Test
    public void testIteratorEmptyList() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        Iterator<Integer> iter = list.iterator();
        
        assertFalse(iter.hasNext());
        assertFalse(iter.hasNext());
    }

    @Test(expected = NoSuchElementException.class)
    public void testIteratorNextOnEmpty() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        Iterator<Integer> iter = list.iterator();
        
        iter.next();
    }

    @Test(expected = NoSuchElementException.class)
    public void testIteratorNextBeyondEnd() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToEnd("only");
        Iterator<String> iter = list.iterator();
        
        iter.next();
        iter.next();
    }

    @Test
    public void testIteratorMultipleHasNextCalls() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(1).addToEnd(2);
        Iterator<Integer> iter = list.iterator();
        
        assertTrue(iter.hasNext());
        assertTrue(iter.hasNext());
        assertTrue(iter.hasNext());
        assertEquals((Integer)1, iter.next());
        
        assertTrue(iter.hasNext());
        assertTrue(iter.hasNext());
        assertEquals((Integer)2, iter.next());
        
        assertFalse(iter.hasNext());
        assertFalse(iter.hasNext());
    }

    @Test
    public void testHeadTailAfterOperations() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        
        list.addToEnd(5);
        assertEquals((Integer)5, list.getFirst());
        assertEquals((Integer)5, list.getLast());
        
        list.retrieveFirstElement();
        assertNull(list.getFirst());
        assertNull(list.getLast());
        assertEquals(0, list.getSize());
    }

    @Test
    public void testRemoveFromBeginningAndEnd() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(1).addToEnd(2).addToEnd(1).addToEnd(3).addToEnd(1);
        
        list.remove(1, Integer::compareTo);
        
        assertEquals(2, list.getSize());
        assertEquals((Integer)2, list.getFirst());
        assertEquals((Integer)3, list.getLast());
    }

    @Test
    public void testRemoveOnlyFirstAndLastElements() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        list.addToEnd("x").addToEnd("y").addToEnd("x");
        
        list.remove("x", String::compareTo);
        
        assertEquals(1, list.getSize());
        assertEquals("y", list.getFirst());
        assertEquals("y", list.getLast());
    }

    @Test
    public void testRetrieveLastFromTwoElements() {
        BasicLinkedList<Integer> list = new BasicLinkedList<>();
        list.addToEnd(10).addToEnd(20);
        
        assertEquals((Integer)20, list.retrieveLastElement());
        assertEquals(1, list.getSize());
        assertEquals((Integer)10, list.getFirst());
        assertEquals((Integer)10, list.getLast());
    }

    @Test
    public void testListStateAfterMixedOperations() {
        BasicLinkedList<String> list = new BasicLinkedList<>();
        
        list.addToEnd("a").addToFront("b").addToEnd("c");
        assertEquals("b", list.retrieveFirstElement());
        assertEquals("c", list.retrieveLastElement());
        
        assertEquals(1, list.getSize());
        assertEquals("a", list.getFirst());
        assertEquals("a", list.getLast());
    }
    
    
    
}