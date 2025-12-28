# OTEL-Test

OpenTelemetry Reference Implementation with Quarkus and Grafana Stack

## Overview

This project demonstrates a complete observability setup using:
- **Quarkus 3.27.0 LTS** with OpenTelemetry
- **Grafana OTEL-LGTM Stack** (Loki, Grafana, Tempo, Mimir)
- **OpenTelemetry Protocol (OTLP)** for all signals (traces, logs, metrics)

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- Podman (or Docker)

### 1. Start the Observability Stack

```bash
./start-observability.sh
```

This starts the Grafana OTEL-LGTM stack with Tempo, Loki, Mimir, and Grafana.

### 2. Start the Application

```bash
./mvnw quarkus:dev
```

### 3. Generate Test Traffic

```bash
./test-observability.sh
```

### 4. View in Grafana

Open http://localhost:3000 (admin/admin)

- **Traces**: Explore → Tempo
- **Logs**: Explore → Loki → Query: `{service_name="greeting-service"}`
- **Metrics**: Explore → Prometheus

## Features

✅ Distributed Tracing with OpenTelemetry  
✅ Structured Logging via OTLP  
✅ Prometheus Metrics via Micrometer  
✅ Automatic Trace-to-Log Correlation  
✅ Zero-Config Grafana Stack  
✅ Production-like Setup  

## Documentation

See [OBSERVABILITY.md](OBSERVABILITY.md) for detailed setup and usage instructions.

## API Endpoints

- `GET /api/timeofday` - Returns time of day greeting
- `GET /api/greeting/{name}` - Returns personalized greeting
- `GET /q/metrics` - Prometheus metrics endpoint
- `GET /q/health` - Health check endpoint

## Technology Stack

- Quarkus 3.27.0 LTS
- OpenTelemetry (Traces & Logs via OTLP)
- Micrometer (Metrics)
- Grafana OTEL-LGTM Stack
- Podman/Docker

## License

MIT
