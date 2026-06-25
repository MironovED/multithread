import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;


public class Main {
    public static String texts[];
    public static AtomicInteger counterForLength3 = new AtomicInteger(0);
    public static AtomicInteger counterForLength4 = new AtomicInteger(0);
    public static AtomicInteger counterForLength5 = new AtomicInteger(0);

    public static void main(String[] args) {
        generateBeautifulText();

        Thread firstStream = new Thread(() -> {
           for (String text : texts) {
               if(isSingleChar(text)) {
                   incrementCounter(text.length());
               }
           }
        });
        firstStream.setName("Поток для увеличения счетчика красивых слов из 3 букв");

        Thread secondStream = new Thread(() -> {
            for (String text : texts) {
                if (isPalindromeOne(text)) {
                    incrementCounter(texts.length);
                }
            }
        });
        secondStream.setName("Поток для увеличения счетчика красивых слов из 4 букв");

        Thread thirdStream = new Thread(() -> {
            for (String text : texts) {
                if (isSortedAscending(text)) {
                    incrementCounter(texts.length);
                }
            }
        });
        thirdStream.setName("Поток для увеличения счетчика красивых слов из 5 букв");

        firstStream.start();
        secondStream.start();
        thirdStream.start();

        while (firstStream.isAlive() && secondStream.isAlive() && thirdStream.isAlive()) {
        }

        System.out.printf("Красивых слов с длиной 3: %d шт", counterForLength3.get());
        System.out.println();
        System.out.printf("Красивых слов с длиной 4: %d шт", counterForLength4.get());
        System.out.println();
        System.out.printf("Красивых слов с длиной 5: %d шт", counterForLength5.get());
    }

    public static boolean isPalindromeOne(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSingleChar(String text) {
        char firstChar = text.charAt(0);
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) != firstChar) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSortedAscending(String text) {
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) < text.charAt(i-1)) {
                return false;
            }
        }
        return true;
    }

    public static void incrementCounter(int length) {
        if (length == 3) {
            counterForLength3.addAndGet(1);
        } else if (length == 4) {
            counterForLength4.addAndGet(1);
        } else {
            counterForLength5.addAndGet(1);
        }
    }

    public static void generateBeautifulText() {
        Random random = new Random();
        texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}