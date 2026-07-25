class Box<T> {
    T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getvalue() {
        return value;
    }
}

public class Generic {
    public static void main(String[] args) {
        Box<String> b = new Box<>();
        b.setValue("value");
        System.out.println(b.getvalue());
    }
}