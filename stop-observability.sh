#!/bin/bash

echo "🛑 Stopping Grafana OTEL-LGTM Stack..."

podman stop grafana-lgtm 2>/dev/null || true
podman rm grafana-lgtm 2>/dev/null || true

echo "✅ Observability stack stopped"
