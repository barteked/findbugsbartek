http://localhost:8087/pop/dancers/swagger-ui/index.html

## HOW TO RUN DB:

```
docker run -d -e MYSQL_PASSWORD=rbzxA71#u^Xvex0D  -e MYSQL_ROOT_PASSWORD=rbzxA71#u^Xvex0D \
-e MYSQL_USER=student \
-i --name pop-dancers-mysql \
-p 5546:3306 \
paniodprogramowania/pop-dancers-mysql
```