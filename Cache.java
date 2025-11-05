import java.util.LinkedList;

public class Cache<T> {
    private final LinkedList<T> items;
    private final int maxSize;
    
    public Cache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Размер кэша должен быть положительным числом");
        }
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }

    













}