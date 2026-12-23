package core.basesyntax;

import java.time.LocalTime;
import java.util.Random;
import java.util.concurrent.Callable;

public class MyThread implements Callable<String> {
    private static final int BOUND = 9;
    private static final int MULTIPLICATOR = 100;

    @Override
    public String call() throws InterruptedException {
        int pause = (new Random().nextInt(BOUND) + 1) * MULTIPLICATOR;
        Thread.sleep(pause);
        return String.format("Task duration was %s ms, execution finished at %s",
                             pause,
                             LocalTime.now());
    }
}
