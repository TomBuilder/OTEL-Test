# Observability Setup - Grafana OTEL-LGTM Stack

This project uses the **Grafana OTEL-LGTM Stack** - a complete, pre-configured observability solution with OpenTelemetry.

## Architecture

```
Quarkus App → OTLP (4317/4318) → OpenTelemetry Collector
                                         ↓
              ┌──────────────────────────┼──────────────────────────┐
              ↓                          ↓                          ↓
        Tempo (Traces)             Loki (Logs)             Mimir (Metrics)
              └──────────────────────────┴──────────────────────────┘
                                   Grafana (UI)
```

## What's Included

The `grafana/otel-lgtm` image provides:
- **Tempo** - Distributed tracing backend
- **Loki** - Log aggregation system
- **Mimir** - Metrics storage (Prometheus-compatible)
- **Pyroscope** - Continuous profiling
- **Grafana** - Unified visualization UI
- **OpenTelemetry Collector** - Built-in OTLP receiver

All components are **pre-configured** and **integrated** out of the box!

## Quick Start

### 1. Start the Observability Stack

```bash
./start-observability.sh
```

This starts a single container with the complete stack.

### 2. Start the Quarkus Application

```bash
./mvnw quarkus:dev
```

The application is configured to send all telemetry (traces, logs, metrics) via OTLP.

### 3. Access Grafana

Open http://localhost:3000
- **Username**: admin
- **Password**: admin

## Configuration

### Quarkus Application ([application.properties](src/main/resources/application.properties))

```properties
# OpenTelemetry Configuration
quarkus.application.name=greeting-service
quarkus.otel.exporter.otlp.endpoint=http://localhost:4318
quarkus.otel.exporter.otlp.protocol=http/protobuf

# Enable OpenTelemetry Logging (Preview Feature)
quarkus.otel.logs.enabled=true
```

### Key Features

1. **Traces** - Automatic instrumentation with `@WithSpan`
2. **Logs** - OpenTelemetry logging (preview) with automatic trace correlation
3. **Metrics** - Micrometer + Prometheus metrics exported via OTLP

## Viewing Data in Grafana

### Traces (Tempo)

1. Navigate to **Explore** → Select **Tempo** datasource
2. Click **Search** → Click **Run query**
3. You'll see all traces from the `greeting-service`
4. Click on a trace to see the full span timeline

### Logs (Loki)

1. Navigate to **Explore** → Select **Loki** datasource
2. Use this query:
   ```logql
   {service_name="greeting-service"}
   ```
3. You'll see all logs with automatic `traceId` and `spanId` correlation
4. Click on any log entry to see detailed fields including trace_id, span_id, and more

### Trace-to-Log Correlation

1. Open a trace in Tempo
2. Look for the **Logs** tab or **Logs for this span** button
3. Grafana automatically links traces to logs using the TraceID!

### Metrics (Mimir/Prometheus)

1. Navigate to **Explore** → Select **Prometheus** datasource
2. Example query for HTTP requests:
   ```promql
   rate(http_server_requests_seconds_count[1m])
   ```

## Ports

| Port | Service |
|------|---------|
| 3000 | Grafana UI |
| 4317 | OTLP gRPC endpoint |
| 4318 | OTLP HTTP endpoint |
| 9090 | Prometheus endpoint |
| 4040 | Pyroscope endpoint |

## Stopping the Stack

```bash
./stop-observability.sh
```

## Why Grafana OTEL-LGTM?

This is the **official Grafana Stack reference implementation** for OpenTelemetry:

✅ **Zero configuration** - Everything works out of the box
✅ **Complete integration** - Traces, logs, metrics, and profiling
✅ **Production-ready** - Same stack as production (Azure App Insights uses similar architecture)
✅ **OpenTelemetry native** - Uses OTLP for everything (no scraping/pulling)
✅ **Easy local development** - Single container, instant setup

## Technology Stack

- **Quarkus 3.27.0 LTS** with OpenTelemetry
- **OpenTelemetry Logging** (Preview Feature)
- **Micrometer** for metrics
- **Grafana OTEL-LGTM** (docker.io/grafana/otel-lgtm:latest)

## Learn More

- [Quarkus OpenTelemetry Guide](https://quarkus.io/guides/opentelemetry)
- [Quarkus OpenTelemetry Logging](https://quarkus.io/guides/opentelemetry-logging)
- [Grafana OTEL-LGTM Docker Image](https://github.com/grafana/docker-otel-lgtm)
