package com.innowise.linkedlist;

import java.util.NoSuchElementException;

public final class MyLinkedList<T> implements ListContract<T> {

    private static final class Node<T> {
        private T value;
        private Node<T> next;
        private Node<T> prev;

        Node(Node<T> prev, T value, Node<T> next) {
            this.prev = prev;
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    @Override
    public int size() {
        return size;
    }


    @Override
    public void addFirst(T el) {
        Node<T> oldHead = head;
        Node<T> x = new Node<>(null, el, oldHead);
        head = x;

        if (oldHead == null) {
            tail = x;
        } else {
            oldHead.prev = x;
        }
        size++;
    }

    @Override
    public void addLast(T el) {
        Node<T> oldTail = tail;
        Node<T> x = new Node<>(oldTail, el, null);
        tail = x;

        if (oldTail == null) {
            head = x;
        } else {
            oldTail.next = x;
        }
        size++;
    }

    @Override
    public void add(int index, T el) {
        checkAddIndex(index);

        if (index == 0) {
            addFirst(el);
            return;
        }
        if (index == size) {
            addLast(el);
            return;
        }

        Node<T> right = nodeAt(index);
        Node<T> left = right.prev;

        Node<T> x = new Node<>(left, el, right);
        left.next = x;
        right.prev = x;

        size++;
    }

    @Override
    public T getFirst() {
        requireNotEmpty();
        return head.value;
    }

    @Override
    public T getLast() {
        requireNotEmpty();
        return tail.value;
    }

    @Override
    public T get(int index) {
        checkElementIndex(index);
        return nodeAt(index).value;
    }

    @Override
    public T removeFirst() {
        requireNotEmpty();
        return unlinkHead();
    }

    @Override
    public T removeLast() {
        requireNotEmpty();
        return unlinkTail();
    }

    @Override
    public T remove(int index) {
        checkElementIndex(index);

        if (index == 0) {
            return unlinkHead();
        }
        if (index == size - 1) {
            return unlinkTail();
        }

        Node<T> x = nodeAt(index);
        Node<T> left = x.prev;
        Node<T> right = x.next;

        left.next = right;
        right.prev = left;

        T out = x.value;
        x.value = null;
        x.prev = null;
        x.next = null;

        size--;
        return out;
    }

    private T unlinkHead() {
        Node<T> x = head;
        T out = x.value;

        Node<T> next = x.next;
        head = next;

        if (next == null) {
            tail = null;
        } else {
            next.prev = null;
        }

        x.value = null;
        x.next = null;

        size--;
        return out;
    }

    private T unlinkTail() {
        Node<T> x = tail;
        T out = x.value;

        Node<T> prev = x.prev;
        tail = prev;

        if (prev == null) {
            head = null;
        } else {
            prev.next = null;
        }

        x.value = null;
        x.prev = null;

        size--;
        return out;
    }

    private Node<T> nodeAt(int index) {
        if (index < (size >>> 1)) {
            Node<T> cur = head;
            for (int i = 0; i < index; i++) {
                cur = cur.next;
            }
            return cur;
        }

        Node<T> cur = tail;
        for (int i = size - 1; i > index; i--) {
            cur = cur.prev;
        }
        return cur;
    }

    private void requireNotEmpty() {
        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index = " + index + ", size = " + size);
        }
    }

    private void checkAddIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index = " + index + ", size = " + size);
        }
    }
}
