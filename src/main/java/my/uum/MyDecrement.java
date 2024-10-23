package my.uum;

import my.uum.SharedNumber;

// File path: src/main/java/my/uum/MyDecrement.java
public class MyDecrement extends Thread {
    private SharedNumber sharedNumber;
    private int x;

    public MyDecrement(SharedNumber sharedNumber, int x) {
        this.sharedNumber = sharedNumber;
        this.x = x;
    }

    @Override
    public void run() {
        for (int i = 0; i < x; i++) {
            sharedNumber.decrement();
        }
    }
}

