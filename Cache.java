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

    public void add(T item){
        if (item == null){
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        items.addLast(item);
        if (items.size() > maxSize){
            items.removeFirst();
        }
    }

    public boolean remove(T item){
        return items.remove(item);
    }

    public boolean exists(T item){
        return items.contains(item);
    }

    public T getFirst(){
        return items.isEmpty() ? null : items.getFirst();
    }
    public T getLast(){
        return items.isEmpty() ? null : items.getLast();
    }

    public T getItemByIndex(int i){
        if (i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }
    
     public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public String toString() {
        return "Cache{size=" + items.size() + ", maxSize=" + maxSize + ", items=" + items + "}";
    }
    public static void main(String[] args) {
        System.out.println("Testing");
        
        Cache<Integer> cache = new Cache<>(3);
        
        System.out.println("\n1. add:");
        cache.add(1);
        cache.add(2);
        cache.add(3);
        System.out.println("After add 1,2,3: " + cache);
        
        cache.add(4);
        System.out.println("After add 4: " + cache);
        
        System.out.println("\n2. Access methods:");
        System.out.println("First element: " + cache.getFirst());
        System.out.println("Last element: " + cache.getLast());
        System.out.println("Element by index 1: " + cache.getItemByIndex(1));
        
        System.out.println("\n3. Checking and deleting:");
        System.out.println("Element 2 exists: " + cache.exists(2));
        System.out.println("Deleting an element 2: " + cache.remove(2));
        System.out.println("After deletion: " + cache);
        
        System.out.println("\n Testing is completed");
    }
}