package listClasses;

import java.util.Comparator;

/**
 * singly linked list extending BasicLinkedList
 * 
 * @author Sai Sohan Gogineni
 */
public class SortedLinkedList<T> extends BasicLinkedList<T> {
    private Comparator<T> comparator;
    /**
     * Creates an empty list that is associated with the specified comparator. It must
     * call the super class constructor to initialize the appropriate variables.
     * 
     * @param comparator -
     */
    public SortedLinkedList(Comparator<T> comparator) {
        super();
        this.comparator = comparator;
    }
    /**
     * Inserts the specified element at the correct position in the sorted list. Notice
     * we can insert the same element several times. Your implementation must traverse
     * the list only once in order to perform the insertion. Do not implement this method
     * using iterators. Notice that you don't need to call any of the super class methods
     * in order to implement this method.
     * 
     * @param element -
     * @return reference to current object.
     */
    public SortedLinkedList<T> add(T element) {
        Node curr = new Node(element);
        //empty list
        if(head == null) {
        	head = tail = curr;
        	deltaSz(1);
        } 
        //insert at front
        else if(comparator.compare(element, head.data) <= 0) {
        	curr.next = head;
        	head = curr;
        	deltaSz(1);
        } 
        //iterate to insertion point and insert
        else {
        	Node temp = head;
        	while(temp.next != null && comparator.compare(temp.next.data, element) < 0) {
        		temp = temp.next;
        	}
        	curr.next = temp.next;
        	temp.next = curr;
        	//if element was last update tail
        	if(curr.next == null) {
        		tail = curr;
        	}
        	deltaSz(1);
        }
        return this;
    }

    /**
     * Implements the remove operation by calling the super class remove method.
     * 
     * @param targetData -
     * @return reference to current object.
     */
    public SortedLinkedList<T> remove(T targetData) {
        super.remove(targetData, comparator);
        return this;
    }

    /**
     * This operation is invalid for a sorted list. An UnsupportedOperationException
     * will be generated using the message "Invalid operation for sorted list."
     * 
     * @param data -
     * @return reference to current object
     * @throws UnsupportedOperationException
     */
    @Override
    public BasicLinkedList<T> addToEnd(T data) {
        throw new UnsupportedOperationException("Invalid operation for sorted list.");
    }

    /**
     * This operation is invalid for a sorted list. An UnsupportedOperationException
     * will be generated using the message "Invalid operation for sorted list."
     * 
     * @param data -
     * @return reference to current object
     * @throws UnsupportedOperationException
     */
    @Override
    public BasicLinkedList<T> addToFront(T data) {
        throw new UnsupportedOperationException("Invalid operation for sorted list.");
    }
}