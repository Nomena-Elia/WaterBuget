package utils;

public record State(int a, int b) {
    @Override 
    public String toString() {
        return "(" + a() + ";" + b() + ")";
    }

    public boolean isSolved(int target) {
        return this.a == target || this.b == target;
    }
}
