package com.flinkmastery.util;

import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.streaming.api.functions.source.SourceFunction;

import java.util.Random;

public class DataGenerators {

    /**
     * Generates random sentences for word count examples
     */
    public static DataStream<String> sentenceSource(StreamExecutionEnvironment env, long recordsPerSecond) {
        return env.addSource(new SentenceSource(recordsPerSecond));
    }

    /**
     * Generates timestamped events with key and value
     */
    public static DataStream<Event> eventSource(StreamExecutionEnvironment env, long recordsPerSecond, int numKeys) {
        return env.addSource(new EventSource(recordsPerSecond, numKeys));
    }

    /**
     * Generates numeric values for aggregation examples
     */
    public static DataStream<KeyedValue> keyedValueSource(StreamExecutionEnvironment env, long recordsPerSecond, int numKeys) {
        return env.addSource(new KeyedValueSource(recordsPerSecond, numKeys));
    }

    // Source implementations
    private static class SentenceSource implements SourceFunction<String> {
        private volatile boolean running = true;
        private final long recordsPerSecond;
        private static final String[] WORDS = {"flink", "streaming", "processing", "data", "apache", "java", "state", "window", "checkpoint"};

        public SentenceSource(long recordsPerSecond) {
            this.recordsPerSecond = recordsPerSecond;
        }

        @Override
        public void run(SourceContext<String> ctx) throws Exception {
            Random random = new Random();
            long sleepTime = 1000 / recordsPerSecond;

            while (running) {
                int sentenceLength = random.nextInt(5) + 3;
                StringBuilder sentence = new StringBuilder();
                for (int i = 0; i < sentenceLength; i++) {
                    sentence.append(WORDS[random.nextInt(WORDS.length)]).append(" ");
                }
                ctx.collect(sentence.toString().trim());
                Thread.sleep(sleepTime);
            }
        }

        @Override
        public void cancel() {
            running = false;
        }
    }

    private static class EventSource implements SourceFunction<Event> {
        private volatile boolean running = true;
        private final long recordsPerSecond;
        private final int numKeys;

        public EventSource(long recordsPerSecond, int numKeys) {
            this.recordsPerSecond = recordsPerSecond;
            this.numKeys = numKeys;
        }

        @Override
        public void run(SourceContext<Event> ctx) throws Exception {
            Random random = new Random();
            long sleepTime = 1000 / recordsPerSecond;

            while (running) {
                String key = "key-" + random.nextInt(numKeys);
                String value = "value-" + random.nextInt(1000);
                long timestamp = System.currentTimeMillis();
                ctx.collect(new Event(key, value, timestamp));
                Thread.sleep(sleepTime);
            }
        }

        @Override
        public void cancel() {
            running = false;
        }
    }

    private static class KeyedValueSource implements SourceFunction<KeyedValue> {
        private volatile boolean running = true;
        private final long recordsPerSecond;
        private final int numKeys;

        public KeyedValueSource(long recordsPerSecond, int numKeys) {
            this.recordsPerSecond = recordsPerSecond;
            this.numKeys = numKeys;
        }

        @Override
        public void run(SourceContext<KeyedValue> ctx) throws Exception {
            Random random = new Random();
            long sleepTime = 1000 / recordsPerSecond;

            while (running) {
                String key = "key-" + random.nextInt(numKeys);
                double value = random.nextDouble() * 100;
                long timestamp = System.currentTimeMillis();
                ctx.collect(new KeyedValue(key, value, timestamp));
                Thread.sleep(sleepTime);
            }
        }

        @Override
        public void cancel() {
            running = false;
        }
    }
}
