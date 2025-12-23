package listClasses;

import java.util.*;

/**
 * basic singly linked list w/ tail pointer using wrapper class method
 * 
 * @author Sai Sohan Gogineni
 */


public class BasicLinkedList<T> implements Iterable<T> {

    /* Node definition */
    protected class Node {
        protected T data;
        protected Node next;

        protected Node(T data) {
            this.data = data;
            next = null;
        }
    }

    /* We have both head and tail */
    protected Node head, tail;

    /* size */
    protected int listSize;
    
    protected void deltaSz(int i) {
    	listSize += i;
    }
    /**
     * Defines an empty linked list. No nodes are created.
     */
    public BasicLinkedList() {
        this.head = null;
        this.tail = null;
        this.listSize = 0; 
    }

    /**
     * Notice you must not traverse the list to compute the size.
     * This method just returns the value of the instance variable you use to keep track of size.
     * @return list size
     */
    public int getSize() {
        return this.listSize;
    }

    /**
     * Adds element to the end of the list. Do not use iterators to implement this method.
     * Must use the tail reference.
     * @param data
     * @return reference to current object
     */
    public BasicLinkedList<T> addToEnd(T data) {
    	if(getSize() == 0) {
    		head = new Node(data);
    		tail = head;
    		deltaSz(1);
    		
    	} else {
    		tail.next = new Node(data);
    		tail = tail.next;
    		deltaSz(1);
    	}
        return this;
    }

    /**
     * Adds element to the front of the list. Do not use iterators to implement this method.
     * @param data
     * @return reference to current object
     */
    public BasicLinkedList<T> addToFront(T data) {
    	if(getSize() == 0) {
    		head = new Node(data);
    		tail = head;
    		deltaSz(1);
    		
    	} else {
    		Node temp = new Node(data);
    		temp.next = head;
    		head = temp;
    		deltaSz(1);
    	}
        return this;
    }

    /**
     * Returns but does not remove the first element from the list.
     * If there are no elements the method returns null.
     * Do not implement this method using iterators.
     * @return data element or null
     */
    public T getFirst() {
        if(getSize() == 0) {
        	return null;
        } 
        return head.data;
    }

    /**
     * Returns but does not remove the last element from the list.
     * If there are no elements the method returns null.
     * Do not implement this method using iterators.
     * Must use the tail reference.
     * @return data element or null
     */
    public T getLast() {
    	if(getSize() == 0) {
        	return null;
        } 
        return tail.data;
    }

    /**
     * Removes and returns the first element from the list.
     * If there are no elements the method returns null.
     * Do not implement this method using iterators.
     * @return data element or null
     */
    public T retrieveFirstElement() {
    	if(getSize() == 0) {
    		return null;
    	} else {
    		T temp = head.data;
    		head = head.next;
    		
    		//removing last node
    		if(head == null) {
    			tail = null;
    		}
    		
    		deltaSz(-1);
    		return temp;
    	}
    }

    /**
     * Removes and returns the last element from the list.
     * If there are no elements the method returns null.
     * Do not implement this method using iterators.
     * Must use the tail reference.
     * @return data element or null
     */
    public T retrieveLastElement() {
        if(getSize() == 0) {
        	return null;
        } else if(getSize() == 1) {
            //removing last node
            T temp = tail.data;
            head = null;
            tail = null;
            deltaSz(-1);
            return temp;
        } else {
        	T temp = tail.data;
        	Node curr = head;
        	
        	while(curr.next != tail) {
        		curr = curr.next;
        	}
        	
        	tail = curr;
        	tail.next = null;
        	deltaSz(-1);
        	return temp;
        }
    }

    /**
     * Removes ALL instances of targetData from the list.
     * Notice that you must remove the elements by performing a single traversal over the list.
     * You may not use any of the other retrieval methods associated with the class.
     * You must use the provided comparator (do not use equals) to find those elements that match the target.
     * Do not implement this method using iterators.
     * @param targetData
     * @param comparator
     * @return reference to current object
     */
    public BasicLinkedList<T> remove(T targetData, Comparator<T> comparator) {
        Node curr = head;
        Node prev = null;
        while(curr != null) {
        	if(comparator.compare(curr.data, targetData) == 0) {
        		//removing from start
        		if(prev == null) {
        			head = curr.next;
        			if(head == null) {
        				tail = null;
        			}
        		} 
        		//removing from mid
        		else {
        			prev.next = curr.next;
        			
        			//removing from end
        			if(curr == tail) {
        				tail = prev;
        			}
        		}	
        		deltaSz(-1);
        		curr = curr.next;
        	} 
        	//no match
        	else {
        		prev = curr;
        		curr = curr.next;
        	}
        }
        return this;
    }

    /**
     * This method must be implemented using an anonymous inner class instance that defines the iterator.
     * Remember that we should be able to call the hasNext() method as many times as we want
     * without changing what is considered the next element.
     * @return iterator
     */
    public Iterator<T> iterator() {
        // TODO: Implement using anonymous inner class
        return new Iterator<T>() {
        	private Node curr = head;
            @Override
            public boolean hasNext() {
                return curr != null;
            }
            @Override
            public T next() {
                if(!hasNext()) {
                	throw new NoSuchElementException();
                } 
                T data = curr.data;
                curr = curr.next;
                return data;
            }
        };
    }

    /**
     * Returns an ArrayList with the element of the linked list in reverse order.
     * This method must be implemented using recursion.
     * @return ArrayList
     */
    public ArrayList<T> getReverseArrayList() {
        ArrayList<T> rev = new ArrayList<T>();
        Node curr = head;
        recHelper(curr, rev);
        return rev;
    }
    
    private void recHelper(Node curr, ArrayList<T> arr) {
    	if(curr == null) return;
    	recHelper(curr.next, arr);
    	arr.add(curr.data);
    }
    /**
     * Returns a new list with the elements of the current list in reverse order.
     * You can assume sharing of data of each node is fine.
     * This method must be implemented using recursion.
     * @return list
     */
    public BasicLinkedList<T> getReverseList() {
        BasicLinkedList<T> other = new BasicLinkedList<T>();
        Node curr = head;
        recHelper2(curr, other);
        return other;
    }
    
    private void recHelper2(Node curr, BasicLinkedList<T> other) {
    	if(curr == null) return;
    	recHelper2(curr.next, other);
    	other.addToEnd(curr.data);
    }
}