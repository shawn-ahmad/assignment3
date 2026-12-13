package sait.sll.utility;

import java.io.Serializable;

public class Node<T> implements Serializable {

    Object data;
    Node<T> next;

    //constructor
    Node(Object d){
        data = d;
        next = null;
    }

    //getters
    public Object getData() {
        return data;
    }

    public Node<T> getNext() {
        return next;
    }

    //setters
    public void setData(Object data) {
        this.data = data;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }
}
