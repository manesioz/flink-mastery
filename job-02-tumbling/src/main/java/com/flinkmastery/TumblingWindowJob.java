package com.flinkmastery;

import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;

/**
 * Job 02: Tumbling Window Aggregation
 *
 * Learning Focus:
 * - TODO: Add learning objectives
 */
public class TumblingWindowJob {

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        StreamExecutionEnvironment env = StreamExecutionEnvironment.createLocalEnvironmentWithWebUI(conf);

        // TODO: Implement job logic

        env.execute("Job 02: Tumbling Window Aggregation");
    }
}
