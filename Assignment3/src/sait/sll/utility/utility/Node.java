package sait.sll.utility;

import java.io.Serializable;

public class Node<T> implements Serializable {

    T data;
    Node<T> next;

    //constructor
    public Node(T data) {
        this.data = data;
    }

    //getters
    public T getData() {
        return data;
    }

    public Node<T> getNext() {
        return next;
    }

    //setters
    public void setData(T data) {
        this.data = data;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }
}
