#!/bin/bash

echo "🧪 Testing Observability Setup..."
echo ""

# Check if LGTM stack is running
if ! podman ps | grep -q grafana-lgtm; then
    echo "❌ Grafana LGTM stack is not running!"
    echo "   Start it with: ./start-observability.sh"
    exit 1
fi

echo "✅ Grafana LGTM stack is running"

# Check if Quarkus app is responding
if ! curl -s http://localhost:8080/api/timeofday > /dev/null 2>&1; then
    echo "❌ Quarkus app is not responding on port 8080"
    echo "   Start it with: ./mvnw quarkus:dev"
    exit 1
fi

echo "✅ Quarkus app is running"
echo ""

# Generate some test traffic
echo "📊 Generating test traffic..."
for i in {1..10}; do
    RESPONSE=$(curl -s http://localhost:8080/api/timeofday)
    echo "   Request $i: $RESPONSE"
    sleep 0.5
done

echo ""
echo "✅ Test traffic generated successfully!"
echo ""
echo "📈 View your data in Grafana:"
echo "   🌐 Open: http://localhost:3000"
echo "   👤 Login: admin / admin"
echo ""
echo "Loki Query to use in Grafana:"
echo "   {service_name=\"greeting-service\"}"
echo ""
