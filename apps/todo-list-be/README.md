```bash
docker-compose -f src/main/docker/docker-compose.yml up
mvn spring-boot:run
```

# Wipe the volume and restart

```bash
docker-compose -f src/main/docker/docker-compose.yml down -v
```

> -v flag deletes the cached pg_data volume
