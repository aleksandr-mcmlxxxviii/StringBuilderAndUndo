package org.example;

import java.util.*;

public final class StringBuilderAndUndo {

    private char[] value;
    private int count = 0;
    private final History history;

    record Snapshot(char[] value, int count){}

    static class History {
        final Deque<Snapshot> snapshots;
        private static final int LIMIT = 100;

        History() {
            snapshots = new ArrayDeque<>();
        }

        void save (char[] chars, int countHistory){
            snapshots.offerLast(new Snapshot(chars, countHistory));
            if(snapshots.size() > LIMIT){
                snapshots.pollFirst();
            }
        }

        Snapshot undo (){
            return snapshots.pollLast();
        }
    }

    StringBuilderAndUndo(){
        value = new char[16];
        history = new History();
    }

    StringBuilderAndUndo(int capacity){
        if (capacity < 0){
            throw new IllegalArgumentException("capacity cannot be negative");
        }

        value = new char[capacity];
        history = new History();
    }

    StringBuilderAndUndo(String str){
        value = str.toCharArray();
        count = value.length;
        history = new History();
    }

    public int compareTo (StringBuilderAndUndo another){
        if (another == null){
            throw new NullPointerException("another cannot be null");
        }

        if (this == another) {
            return 0;
        }

        return new String(this.value).compareTo(new String(another.value));
    }

    public int length() {
        return count;
    }

    public int capacity() {
        return value.length;
    }

    public StringBuilderAndUndo append(String str) {
        if (str == null) {
            throw new IllegalArgumentException("str cannot be null");
        }

        int length = str.length();

        if (length > 0) {
            history.save(value.clone(), count);
            char[] anotherCharArray = str.toCharArray();
            if ((count + length) <= value.length) {
                System.arraycopy(anotherCharArray, 0, value, count, anotherCharArray.length);
            } else {
                int capacity = value.length;
                while (capacity < (count + length)) {
                    capacity = capacity * 2;
                }
                char[] newCharArray = new char[capacity];
                System.arraycopy(value, 0, newCharArray, 0, count);
                System.arraycopy(anotherCharArray, 0, newCharArray, count, anotherCharArray.length);
                value = newCharArray;
            }
            count = count + length;
        }

        return this;
    }

    public StringBuilderAndUndo undo(){

        Snapshot snapshot = history.undo();
        if(snapshot != null){
            value = snapshot.value();
            count = snapshot.count();
        }

        return this;
    }

    @Override
    public String toString() {
        return new String(value, 0 , count);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StringBuilderAndUndo that = (StringBuilderAndUndo) o;
        return count == that.count && Objects.deepEquals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(value), count);
    }
}
