package core.basesyntax;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;

public class MyThread implements Callable<String> {
    @Override
    public String call() throws InterruptedException {
        int duration = ThreadLocalRandom.current().nextInt(100,500);
        Thread.sleep(duration);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSSSSS");
        String finishTime = LocalTime.now().format(formatter);
        return String.format(
                "Task duration was %d ms, execution finished at %s",
                duration,
                finishTime);
    }
}
