import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static AtomicInteger countForThree = new AtomicInteger(0);
    public static AtomicInteger countForFour = new AtomicInteger(0);
    public static AtomicInteger countForFive = new AtomicInteger(0);

    public static void main(String[] args) {

        Random random = new Random();
        String[] texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }

        new Thread(() -> {
            for (String text : texts) {
                boolean flag = true;
                for (int i = 0; i < text.length() / 2; i++) {
                    if (text.charAt(i) != text.charAt(text.length() - i - 1)) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    switchAdd(text.length());
                }
            }
        });

        new Thread(() -> {
            for (String text : texts) {
                boolean flag = true;
                char one = text.charAt(0);
                for (int i = 1; i < text.length(); i++) {
                    if (one != text.charAt(i)) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    switchAdd(text.length());
                }
            }
        }).start();

        new Thread(() -> {
            for (String text : texts) {
                boolean flag = true;
                for (int i = 0; i < text.length() - 1; i++) {
                    if (text.charAt(i) > text.charAt(i + 1)) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    switchAdd(text.length());
                }
            }
        }).start();

        System.out.println("Красивых слов с длиной 3: " + countForThree + " шт\n" +
                "Красивых слов с длиной 4: " + countForFour + " шт\n" +
                "Красивых слов с длиной 5: " + countForFive + " шт\n");

    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }

    public static void switchAdd(int length) {
        switch (length) {
            case 3 -> countForThree.getAndIncrement();
            case 4 -> countForFour.getAndIncrement();
            case 5 -> countForFive.getAndIncrement();
        }
    }

}
