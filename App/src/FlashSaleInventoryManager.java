import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FlashSaleInventoryManager {

    // HashMap for instant stock lookup
    private Map<String, AtomicInteger> inventory = new HashMap<>();

    // Waiting list using LinkedHashMap (FIFO order)
    private Map<String, LinkedHashMap<Integer, Integer>> waitingList = new HashMap<>();

    // Initialize product with stock
    public void addProduct(String productId, int stock) {
        inventory.put(productId, new AtomicInteger(stock));
        waitingList.put(productId, new LinkedHashMap<>());
    }

    // Check stock in O(1)
    public int checkStock(String productId) {
        AtomicInteger stock = inventory.get(productId);
        if (stock == null) {
            System.out.println("Product not found.");
            return -1;
        }
        return stock.get();
    }

    // Purchase item (thread-safe)
    public synchronized void purchaseItem(String productId, int userId) {
        AtomicInteger stock = inventory.get(productId);

        if (stock == null) {
            System.out.println("Product not found.");
            return;
        }

        if (stock.get() > 0) {
            int remaining = stock.decrementAndGet();
            System.out.println("User " + userId + " → Purchase SUCCESS. Remaining stock: " + remaining);
        } else {
            LinkedHashMap<Integer, Integer> queue = waitingList.get(productId);
            int position = queue.size() + 1;
            queue.put(userId, position);

            System.out.println("User " + userId + " → Stock unavailable. Added to waiting list at position #" + position);
        }
    }

    // Show waiting list
    public void showWaitingList(String productId) {
        LinkedHashMap<Integer, Integer> queue = waitingList.get(productId);

        System.out.println("\nWaiting List:");
        for (Map.Entry<Integer, Integer> entry : queue.entrySet()) {
            System.out.println("User " + entry.getKey() + " → Position " + entry.getValue());
        }
    }

    // Performance test with concurrent users
    public static void main(String[] args) throws InterruptedException {

        FlashSaleInventoryManager manager = new FlashSaleInventoryManager();

        String product = "IPHONE15_256GB";

        manager.addProduct(product, 100);

        System.out.println("checkStock(\"IPHONE15_256GB\") → " +
                manager.checkStock(product) + " units available\n");

        int totalUsers = 120; // simulate 120 users trying to buy

        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= totalUsers; i++) {
            final int userId = i;

            Thread t = new Thread(() -> {
                manager.purchaseItem(product, userId);
            });

            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("\nFinal Stock: " + manager.checkStock(product));

        manager.showWaitingList(product);
    }
}