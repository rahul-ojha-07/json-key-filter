package in.rahulojha.chat.jsonkeyfilter.model;

public class PatternNode {
    private String value;
    private boolean isArray;
    PatternNode prev;
    PatternNode next;



    public PatternNode() {
        this.value = "";
        prev = null;
        next = null;
    }

    public PatternNode(String val) {
        this.value = val;
    }

    public PatternNode(String val, PatternNode prev, PatternNode next) {
        this.value = val;
        this.prev = prev;
        this.next = next;
    }

    static PatternNode fromPatternString(String pattern) {
        PatternNode root = new PatternNode();
        String[] keys = pattern.split("\\.");
        root.setValue(keys[0]);


    }


    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean isArray() {
        return isArray;
    }

    public void setArray(boolean array) {
        isArray = array;
    }

    public PatternNode getPrev() {
        return prev;
    }

    public void setPrev(PatternNode prev) {
        this.prev = prev;
    }

    public PatternNode getNext() {
        return next;
    }

    public void setNext(PatternNode next) {
        this.next = next;
    }
}
