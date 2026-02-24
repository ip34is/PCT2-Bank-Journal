package pc;

public class PCTest {
    public static void main(String[] args) {
        Drop drop = new Drop();
        int arraySize = 5000;

        Thread producer = new Thread(() -> {
            int[] message = new int[arraySize];
            for (int i = 0; i < arraySize; i++) message[i] = i;
            drop.put(message);
            System.out.println("Producer: Масив розміром " + arraySize + " надіслано.");
        });

        Thread consumer = new Thread(() -> {
            int[] result = drop.take();
            System.out.println("Consumer: Отримано масив. Останній елемент: " + result[result.length - 1]);
        });

        producer.start();
        consumer.start();
    }
}