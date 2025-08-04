package xyz.sadiulhakim;

public class CharacterNode {
    private char value;
    private CharacterNode next;
    private CharacterNode prev;

    public CharacterNode(char value, CharacterNode next, CharacterNode prev) {
        this.value = value;
        this.next = next;
        this.prev = prev;
    }

    public CharacterNode(char value) {
        this.value = value;
        this.next = null;
        this.prev = null;
    }

    public char getValue() {
        return value;
    }

    public CharacterNode getNext() {
        return next;
    }

    public void setNext(CharacterNode next) {
        this.next = next;
    }

    public void setValue(char value) {
        this.value = value;
    }

    public void setPrev(CharacterNode prev) {
        this.prev = prev;
    }

    public CharacterNode getPrev() {
        return prev;
    }

    @Override
    public String toString() {
        return "CharacterNode{" +
                "value=" + value +
                '}';
    }
}
