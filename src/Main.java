public class Main {
    public static void measure(String label, Runnable action) {
        long start = System.nanoTime();
        action.run();
        long end = System.nanoTime();
        // Đổi ra miligiây (ms) để dễ nhìn
        System.out.println(label + ": " + (end - start) / 1_000_000.0 + " ms");
    }

    public static void main(String[] args) {
        Comparison arrayStore = new ArrayListStore();
        Comparison linkedStore = new LinkedListStore();

        System.out.println("--- So sánh Truy cập (GET) ---");
        measure("ArrayList Access", arrayStore::access);
        measure("LinkedList Access", linkedStore::access);

        System.out.println("\n--- So sánh Chèn vào đầu (ADD AT 0) ---");
        measure("ArrayList Insert", arrayStore::insert);
        measure("LinkedList Insert", linkedStore::insert);
    }

    // Kết quả: Truy cập: ArrayList:2ms, LinkedList:8s; Chèn: ArrayList: 1,5s, LinkedList: 11ms
}