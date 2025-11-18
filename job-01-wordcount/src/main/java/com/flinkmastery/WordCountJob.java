package com.flinkmastery;

import com.flinkmastery.util.DataGenerators;


import org.apache.flink.api.common.functions.FlatMapFunction;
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
        Configuration conf = new Configuration();
        StreamExecutionEnvironment env = StreamExecutionEnvironment.createLocalEnvironmentWithWebUI(conf);

        DataStream<String> sentences = DataGenerators.sentenceSource(env, 100);

        DataStream<WordCount> wordCounts = sentences
            .flatMap(new Tokenizer())
            .keyBy(value -> value.getWord())
            .reduce((value1, value2) -> new WordCount(value1.getWord(), value1.getCount() + value2.getCount()));

        wordCounts.print();

        env.execute("Job 01: Word Count");
    }

    public static final class Tokenizer implements FlatMapFunction<String, WordCount> {
        @Override
        public void flatMap(String sentence, Collector<WordCount> out) {
            for (String word : sentence.split("\\s+")) {
                out.collect(new WordCount(word, 1));
            }
        }
    }
}
