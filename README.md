# Flink Mastery

Progressive learning through 15 Flink jobs of increasing complexity.

## Quick Start

```bash
# Build all jobs
mvn clean install

# Run a job (builds FAT JAR and executes)
cd job-01-wordcount
mvn clean package && java -jar target/job-01-wordcount-1.0-SNAPSHOT.jar
```

View the Flink Web UI at http://localhost:8081 to analyze execution graphs.

## Jobs

| Job | Name | Focus |
|-----|------|-------|
| 01 | wordcount | Basic DataStream API, operator chaining |
| 02 | tumbling | Tumbling windows, event time |
| 03 | sliding | Sliding windows, overlap |
| 04 | sessions | Session windows, dynamic windows |
| 05 | valuestate | ValueState, KeyedProcessFunction |
| 06 | mapstate | MapState, TTL, deduplication |
| 07 | liststate | ListState, sorting in state |
| 08 | broadcast | BroadcastState, control streams |
| 09 | async-io | Async I/O, enrichment |
| 10 | side-outputs | Side outputs, multi-sink |
| 11 | joins | Interval joins, state buffering |
| 12 | cep | Pattern detection, CEP |
| 13 | file-sink | Exactly-once file sink |
| 14 | custom-part | Custom partitioning |
| 15 | queryable | Queryable state |

## Flink Web UI

Jobs run with Web UI at http://localhost:8081 - view execution graphs there.
