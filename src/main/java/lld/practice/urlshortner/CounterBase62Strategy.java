package lld.practice.urlshortner;


import java.util.concurrent.atomic.AtomicLong;

public class CounterBase62Strategy implements ShortCodeGenerationStrategy {

    private final AtomicLong counter;

    public CounterBase62Strategy(AtomicLong initialValue) {
        this.counter = initialValue;
    }

    @Override
    public String generateCode() {
        return Base62Encoder.encode(counter.getAndIncrement());
    }
}
