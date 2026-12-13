package sait.sll.utility;

import sait.sll.problemdomain.User;

import java.io.*;

public class SLL<T> implements LinkedListADT, Serializable {

    private int size;
    private Node<T> head;

    @Override
    public boolean isEmpty() {

        return head == null;

    } //done

    @Override
    public void clear() {
        //clears all elements from the list
        head = null;
    } //done

    @Override
    public void append(Object data) {

        Node<T> current = head;
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
            size = 1;
            return;
        }
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        size++;

    } //done

    @Override
    public void prepend(Object data) {

        SLL<T> list = new SLL<>();
        Node<T> newItem = new Node<>(data);
        newItem.next = head;
        head = newItem;
        size++;

    } //done

    public Node<T> removeFirst() {

        Node<T> current = head;

        if (head == null) {
            System.out.println("List is empty, nothing to remove.");
            return null;
        } else if (current.next == null) {
            head = null;
            size--;
            return null;
        } else {
            head = current.next;
            size--;
        }

        return current;

    } //done

    public Node<T> removeLast() {

        Node<T> current = head;

        //check if list is empty
        if (head == null) {
            System.out.println("List is empty, nothing to remove.");
            return null;
        }

        //check if only one item exists
        if (current.next == null) {
            head = null;
            size--;
            return null;
        }

        //find penultimate node
        Node<T> penultimateNode = head;
        while (penultimateNode.next.next != null) {
            penultimateNode = penultimateNode.next;
        }

        penultimateNode.next = null;
        size--;
        return current;

    } //done

    public Node<T> removeByIndex(int index) throws IndexOutOfBoundsException {

        Node<T> current = head;
        Node<T> previous = null;

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + "Size: " + size);
        }

        int idx = 0;

        //check if list is empty
        if (head == null) {
            System.out.println("List is empty, nothing to remove.");
            return null;
        }

        //check if only one item exists
        if (current.next == null) {
            head = null;
            size--;
            return current;
        }

        while (current != null) {

            if (index == 0) {
                //special case - removing first item
                head = current.next;
                size--;
                return current;

            } else if (index == idx) {

                previous.next = current.next;
                current = null;
                size--;
                return current;

            }

            previous = current;
            current = current.next;
            idx++;
        }

        return current;

    } //done

    @Override
    public void insert(Object data, int index) throws IndexOutOfBoundsException {

        Node<T> insertedItem = new Node<>(data);

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + "Size: " + size);
        }

        int idx = 0;
        Node<T> previous = head;

        while (idx < index - 1) {
            idx++;
            previous = previous.next;
        }

        if (previous == null || index == 0) {
            insertedItem.next = head;
            head = insertedItem;
            size++;
        } else {
            insertedItem.next = previous.next;
            previous.next = insertedItem;
            size++;
        }
    } //done

    @Override
    public void replace(Object data, int index) throws IndexOutOfBoundsException {

        int idx = 0;
        Node<T> current = head;
        Node<T> previous = head;
        Node<T> newItem = new Node<>(data);

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + "Size: " + size);
        }

        if (head == null) {
            System.out.println("List is empty, there is nothing to replace.");

        }

        while (current != null) {

            if (idx == index) {
                newItem.next = current.next;
                previous.next = newItem;
            }

            previous = current;
            current = current.next;
            idx++;

        }
    } //done

    @Override
    public int size() {
        return size;
    } //done

    @Override
    public void delete(int index) throws IndexOutOfBoundsException {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + " Size: " + size);
        }

        int idx = 0;
        Node<T> current = head;
        Node<T> previous = null;

        while (idx < index) {
            idx++;
            previous = current;
            current = current.next;
        }

        if (previous == null) {
            head = current.next;
            size--;
        } else {
            previous.next = current.next;
            size--;
        }

    } //done

    @Override
    public Object retrieve(int index) throws IndexOutOfBoundsException {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + " Size: " + size);
        }

        Node<T> current = head;

        int idx = 0;
        while (idx < index) {
            idx++;
            current = current.next;
        }

        return current.data;

    } //done

    @Override
    public int indexOf(Object data) {

        int index = 0;
        Node<T> current = head;

        while (current != null) {
            if (current.data == data) {
                return index;
            }
            index++;
            current = current.next;

        }
        return -1;
    } //done

    @Override
    public boolean contains(Object data) {

        Node<T> current = head;

        while (current != null) {
            if (current.data == data) {
                return true;
            }

            current = current.next;

        }

        return false;
    } //done

    public void serializeList(SLL<T> data, String fileName) throws IOException {

        try {

            FileOutputStream file = new FileOutputStream(fileName);
            ObjectOutputStream output = new ObjectOutputStream(file);
            output.writeObject(data);
            output.close();

        } catch (Exception e) {

            System.out.println("System error, cannot write file");
            e.printStackTrace();
        }

    } //done

    public LinkedListADT deserializeList(String fileName) throws IOException, ClassNotFoundException {

        try {

            File file = new File(fileName);
            FileInputStream fileInput = new FileInputStream(fileName);
            ObjectInputStream objectInput = new ObjectInputStream(fileInput);
            LinkedListADT userList = (LinkedListADT) objectInput.readObject();
            objectInput.close();
            fileInput.close();

            return userList;

        } catch (Exception e) {
            System.out.println("File not found");
            e.printStackTrace();
        }

        return null;
    } //done

}


