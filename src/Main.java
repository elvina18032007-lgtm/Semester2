import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] data = new int[10000];
        Random rand = new Random();
        Set<Integer> used = new HashSet<>();
        int j = 0;
        while (j < 10000) {
            int val = rand.nextInt(100000);
            if (used.add(val)) data[j++] = val;
        }

        RedBlackTree tree = new RedBlackTree();
        List<Measurement> insertResults = new ArrayList<>(10000);
        List<Measurement> searchResults = new ArrayList<>(100);
        List<Measurement> deleteResults = new ArrayList<>(1000);

        for (int val : data) {
            tree.resetOperations();
            long start = new Date().getTime();
            tree.insert(val);
            long end = new Date().getTime();
            insertResults.add(new Measurement(end - start, tree.getOperations()));
        }

        Set<Integer> searchIdx = new HashSet<>();
        while (searchIdx.size() < 100) searchIdx.add(rand.nextInt(10000));
        for (int i : searchIdx) {
            tree.resetOperations();
            long start = new Date().getTime();
            tree.search(data[i]);
            long end = new Date().getTime();
            searchResults.add(new Measurement(end - start, tree.getOperations()));
        }

        Set<Integer> deleteIdx = new HashSet<>();
        while (deleteIdx.size() < 1000) deleteIdx.add(rand.nextInt(10000));
        for (int i : deleteIdx) {
            tree.resetOperations();
            long start = new Date().getTime();
            tree.delete(data[i]);
            long end = new Date().getTime();
            deleteResults.add(new Measurement(end - start, tree.getOperations()));
        }

        printAverage("Вставка (Insert)", insertResults);
        printAverage("Поиск (Search)", searchResults);
        printAverage("Удаление (Delete)", deleteResults);
    }

    private static void printAverage(String label, List<Measurement> results) {
        if (results.isEmpty()) return;
        long sumTime = 0, sumOps = 0;
        for (Measurement m : results) { sumTime += m.time; sumOps += m.operations; }
        System.out.printf("%-20s | Среднее время: %6.3f мс | Среднее операций: %6.2f%n",
                label, (double) sumTime / results.size(), (double) sumOps / results.size());
    }
}