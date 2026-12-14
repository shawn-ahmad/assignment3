package sait.sll.utility;

import java.io.Serializable;

/**
 * Represents a node in a singly linked list.
 *
 * @param <T> type of data stored in the node.
 */
public class Node<T> implements Serializable {

    private T data;
    private Node<T> next;

    /**
     * Creates a node containing the specified data.
     *
     * @param data element to store.
     */
    public Node(T data) {
        this.data = data;
    }

    /** @return data stored in this node. */
    public T getData() {
        return data;
    }

    /** @return reference to the next node, or null if none. */
    public Node<T> getNext() {
        return next;
    }

    /** @param data new data to store in this node. */
    public void setData(T data) {
        this.data = data;
    }

    /** @param next reference to the next node. */
    public void setNext(Node<T> next) {
        this.next = next;
    }
}
