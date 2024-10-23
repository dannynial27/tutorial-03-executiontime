package my.uum;
import my.uum.SharedNumber;

// File path: src/main/java/my/uum/MyIncrement.java

public class MyIncrement extends Thread {
    private SharedNumber sharedNumber;
    private int x;

    public MyIncrement(SharedNumber sharedNumber, int x) {
        this.sharedNumber = sharedNumber;
        this.x = x;
    }

    @Override
    public void run() {
        for (int i = 0; i < x; i++) {
            sharedNumber.increment();
        }
    }
}

