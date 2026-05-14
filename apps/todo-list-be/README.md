# Wipe the volume and restart

```bash
docker-compose -f src/main/docker/docker-compose.yml down -v
```

> -v flag deletes the cached pg_data volume
