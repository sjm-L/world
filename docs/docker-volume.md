# 도커 볼륨

`docker compose down` 하면 DB 데이터도 날아가는지 확인해 봄.

테이블 하나 만들어서 값 넣고, down 했다가 다시 up 하고 조회.

```sql
CREATE TABLE test_box (note VARCHAR(100));
INSERT INTO test_box VALUES ('Sorian was here');
SELECT * FROM test_box;
```

그대로 있음. 컨테이너는 새로 만들어지는데 데이터는 볼륨(`mysql-data`)에 있어서 안 지워진다.
`down -v`는 볼륨까지 지우니까 주의.

## 윈도우에서 막힌 것

- `no configuration file provided` - world 폴더가 아닌 데서 실행함
- `variable is not set` - `.env`는 git에 안 올라가서 새로 만들어야 됨
- `ports are not available` - 윈도우에 깔려 있던 MySQL이 3306을 쓰고 있었음. 서비스 끄고 해결
