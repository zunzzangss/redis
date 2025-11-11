# redis

```bash
curl -X POST -H "Content-Type: application/json" \
     -d '{"key":"theme","value":"dark"}' \
     http://localhost:8081/config
```

```bash
curl http://localhost:8082/config/theme
```