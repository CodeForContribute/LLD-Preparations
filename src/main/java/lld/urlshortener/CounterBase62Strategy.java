package lld.urlshortener;

import java.util.concurrent.atomic.AtomicLong;

public class CounterBase62Strategy implements ShortCodeGenerationStrategy {
    private final AtomicLong counter;

    public CounterBase62Strategy(long initialValue) {
        this.counter = new AtomicLong(initialValue);
    }

    @Override
    public String generateCode() {
        return Base62Encoder.encode(counter.getAndIncrement());
    }
}
