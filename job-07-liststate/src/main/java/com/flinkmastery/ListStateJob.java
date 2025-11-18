package com.flinkmastery;

import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;

/**
 * Job 07: ListState + Sorting Pattern
 *
 * Learning Focus:
 * - TODO: Add learning objectives
 */
public class ListStateJob {

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        StreamExecutionEnvironment env = StreamExecutionEnvironment.createLocalEnvironmentWithWebUI(conf);

        // TODO: Implement job logic

        env.execute("Job 07: ListState + Sorting Pattern");
    }
}
