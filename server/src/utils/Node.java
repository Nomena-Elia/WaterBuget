package utils;

public record Node(State state, int pi) implements Comparable<Node> {
    public int compareTo(Node other) {
        return Integer.compare(this.pi, other.pi);
    }
}
