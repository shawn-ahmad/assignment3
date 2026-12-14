package sait.sll.utility;

import java.io.Serializable;

/**
 * Singly linked list implementation of {@link LinkedListADT}.
 *
 * @param <T> type of elements held in this list.
 */
public class SLL<T> implements LinkedListADT<T>, Serializable {

    private Node<T> head;
    private int size;

    /** {@inheritDoc} */
    @Override
    public boolean isEmpty() {
        return head == null;
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    /** {@inheritDoc} */
    @Override
    public void append(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        size++;
    }

    /** {@inheritDoc} */
    @Override
    public void prepend(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.setNext(head);
        head = newNode;
        size++;
    }

    /**
     * Inserts an element at the specified index (0 to size inclusive).
     *
     * @param data  element to insert.
     * @param index position to insert at.
     * @throws IndexOutOfBoundsException if index is negative or greater than size.
     */
    @Override
    public void insert(T data, int index) throws IndexOutOfBoundsException {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            prepend(data);
            return;
        }

        // Traverse to the node immediately before the insertion point
        Node<T> prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.getNext();
        }
        Node<T> newNode = new Node<>(data);
        newNode.setNext(prev.getNext());
        prev.setNext(newNode);
        size++;
    }

    /**
     * Replaces the element at the specified index.
     *
     * @param data  replacement element.
     * @param index position to replace.
     * @throws IndexOutOfBoundsException if index is negative or >= size.
     */
    @Override
    public void replace(T data, int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        current.setData(data);
    }

    /** {@inheritDoc} */
    @Override
    public int size() {
        return size;
    }

    /**
     * Deletes the element at the specified index.
     *
     * @param index position of the element to remove.
     * @throws IndexOutOfBoundsException if index is negative or >= size.
     */
    @Override
    public void delete(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            head = head.getNext();
        } else {
            // Link the previous node directly to the node after the deleted one
            Node<T> prev = head;
            for (int i = 0; i < index - 1; i++) {
                prev = prev.getNext();
            }
            prev.setNext(prev.getNext().getNext());
        }
        size--;
    }

    /**
     * Retrieves the element at the specified index.
     *
     * @param index position of the element to retrieve.
     * @return element at the given index.
     * @throws IndexOutOfBoundsException if index is negative or >= size.
     */
    @Override
    public T retrieve(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }

    /**
     * Finds the first index of an element using value equality.
     *
     * @param data element to search for.
     * @return index of the first match, or -1 if not found.
     */
    @Override
    public int indexOf(T data) {
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            // Null-safe value equality instead of reference equality (==)
            if (data == null ? current.getData() == null : data.equals(current.getData())) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }

    /** {@inheritDoc} */
    @Override
    public boolean contains(T data) {
        return indexOf(data) != -1;
    }
}
