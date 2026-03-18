package src;

public class User<T> {
    private T id;
    private String name;

    public User(T id, String name) {
        this.id = id;
        this.name = name;
    }

    public T getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
