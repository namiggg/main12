public class GCDemo {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        // Byte massivi yaddaşda yer tutmaq üçündür
        class Order {
            byte[] data = new byte[1024 * 1024]; // 1MB
        }

        for (int i = 0; i < 10000; i++) {
            new Order(); // Obyekt yaranır, amma saxlanılmır (zibilə çevrilir)

            if (i % 50 == 0) {
                long freeMemory = runtime.freeMemory() / (1024 * 1024);
                long totalMemory = runtime.totalMemory() / (1024 * 1024);
                System.out.println("Sıra: " + i + " | Sərbəst: " + freeMemory + "MB | Ümumi: " + totalMemory + "MB");
            }

            try { Thread.sleep(50); } catch (InterruptedException e) {}
        }
    }
}