package com.flinkmastery;

import com.flinkmastery.util.DataGenerators;
import org.apache.flink.api.common.functions.FlatMapFunction;
import org.apache.flink.api.java.tuple.Tuple2;
import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.util.Collector;

/**
 * Job 01: Stateless Word Count
 *
 * Learning Focus:
 * - Basic DataStream API (map, flatMap, keyBy, sum)
 * - Operator chaining
 * - Task slots and parallelism
 * - Hash partitioning
 */
public class WordCountJob {

    public static void main(String[] args) throws Exception {
        // Set up execution environment with Web UI
        Configuration conf = new Configuration();
        StreamExecutionEnvironment env = StreamExecutionEnvironment.createLocalEnvironmentWithWebUI(conf);

        // Generate sentences at 100 records/second
        DataStream<String> sentences = DataGenerators.sentenceSource(env, 100);

        // TODO: Implement word count logic
        // 1. Split sentences into words
        // 2. Convert to (word, 1) tuples
        // 3. Key by word
        // 4. Sum counts
        // 5. Print results

        DataStream<Tuple2<String, Integer>> wordCounts = sentences
            .flatMap(new Tokenizer())
            .keyBy(value -> value.f0)
            .sum(1);

        wordCounts.print();

        env.execute("Job 01: Word Count");
    }

    public static final class Tokenizer implements FlatMapFunction<String, Tuple2<String, Integer>> {
        @Override
        public void flatMap(String sentence, Collector<Tuple2<String, Integer>> out) {
            for (String word : sentence.split("\\s+")) {
                out.collect(new Tuple2<>(word, 1));
            }
        }
    }
}
