#!/bin/bash

echo "🚀 Starting Grafana OTEL-LGTM Stack..."

# Stop and remove old containers
echo "Cleaning up old containers..."
podman rm -f grafana-lgtm 2>/dev/null || true

# Start Grafana OTEL-LGTM (all-in-one: Loki, Grafana, Tempo, Mimir + OTel Collector)
echo "Starting Grafana OTEL-LGTM container..."
podman run -d \
  --name grafana-lgtm \
  -p 3000:3000 \
  -p 4317:4317 \
  -p 4318:4318 \
  docker.io/grafana/otel-lgtm:latest

echo "Waiting for services to start..."
sleep 15

echo ""
echo "✅ Grafana OTEL-LGTM Stack is running!"
echo ""
echo "📡 Architecture (OpenTelemetry):"
echo "  Quarkus App → OTLP (4317 gRPC / 4318 HTTP) → OpenTelemetry Collector"
echo "                                                         ↓"
echo "                           ┌─────────────────────────────┼─────────────────────────────┐"
echo "                           ↓                             ↓                             ↓"
echo "                     Tempo (Traces)                Loki (Logs)                  Mimir (Metrics)"
echo "                           └─────────────────────────────┴─────────────────────────────┘"
echo "                                                   Grafana (UI)"
echo ""
echo "Access:"
echo "  📊 Grafana UI:       http://localhost:3000 (login: admin/admin)"
echo "  🔄 OTLP gRPC:        localhost:4317"
echo "  🔄 OTLP HTTP:        localhost:4318"
echo ""
echo "Features:"
echo "  ✓ Tempo - Distributed Traces (auto-configured)"
echo "  ✓ Loki - Logs (auto-configured)"
echo "  ✓ Mimir - Metrics (auto-configured)"
echo "  ✓ OpenTelemetry Collector (built-in)"
echo "  ✓ Trace-to-Log correlation (built-in)"
echo ""
echo "Check status: sudo podman ps"
echo "Check logs:   sudo podman logs grafana-lgtm"
echo "Stop:         ./stop-observability.sh"
echo ""
