import java.util.*;
import java.util.concurrent.*;

public class Main {
    //должна хранить в ключах попавшиеся частоты буквы 'R', а в значениях — количество раз их появления.
    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();
    
    public static void main(String[] args) {
        ExecutorService threadPool = Executors.newFixedThreadPool(1000);
        List<Future> threads = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            Future thread =  threadPool.submit(() -> {
                int result = (int) generateRoute("RLRFR", 100).chars().filter(s -> s == 'R').count();
                synchronized (sizeToFreq) {
                    if (sizeToFreq.containsKey(result)) {
                        sizeToFreq.replace(result, sizeToFreq.get(result) + 1);
                    } else {
                        sizeToFreq.put(result, 1);
                    }
                }
            });
            threads.add(thread);
        }

        for (Future thread : threads) {
            thread.get();
        }

        if(threadPool.isTerminated()) {
            int max = sizeToFreq.values()
                    .stream()
                    .max(Integer::compareTo)
                    .get();
            int value = sizeToFreq.entrySet()
                    .stream()
                    .filter(o -> o.getValue().equals(max))
                    .findFirst()
                    .get()
                    .getKey();

            System.out.printf("Самое частое количество повторений {} (встретилось {} раз)", value, max);
            System.out.println("Другие размеры:");
            sizeToFreq.forEach((k, v) -> {
                System.out.printf("- {} ({} раз)", k, v);
            });
        }
    }

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }
}