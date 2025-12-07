Key-Value Database


List all entries:

```shell
& curl.exe -X GET "http://localhost:8080/kv"
```
Get entry:

```shell
& curl.exe -X GET "http://localhost:8080/kv/name"
```

Insert entry:
```shell
& curl.exe -X POST "http://localhost:8080/kv/name" -d "value"
```
Update entry:
```shell
& curl.exe -X PATCH "http://localhost:8080/kv/version" -H "Content-Type: text/plain" -d "0.1.1"
```
Upsert entry:
```shell
& curl.exe -X PUT "http://localhost:8080/kv/version" -H "Content-Type: text/plain" -d "0.1.1"
```
Delete entry:
```shell
& curl.exe -X DELETE "http://localhost:8080/kv/foo"
```