# 도커 볼륨 실험

2026-12-24에 해 본 실험 기록

## 궁금했던 것

MySQL 컨테이너를 없애면 안에 넣은 데이터도 같이 없어질까?

## 한 것

1. `docker compose up -d`로 MySQL을 켰다.
2. `test_box` 표를 만들고 `Sorian was here`를 넣었다.
3. `docker compose down`으로 컨테이너를 없앴다.
4. 다시 `docker compose up -d`로 새 컨테이너를 만들고 `SELECT`로 확인했다.

결과: 데이터가 그대로 남아 있었다.

## 알게 된 것

- 처음에는 MySQL만 껐다 켠 느낌이었는데, `down`은 컨테이너를 아예 없애는 명령이었다.
- 데이터는 컨테이너 안이 아니라 볼륨(`mysql-data`)에 있어서 남는다.
- 볼륨에 있어도 `DELETE`나 `docker compose down -v`로 지우면 없어진다.
- 볼륨은 컴퓨터마다 따로 있다.

## 막혔던 것

- `no configuration file provided`: `compose.yaml`이 없는 폴더에서 실행했다.
- `variable is not set`: 새 컴퓨터에 `.env`가 없었다.
- `ports are not available`: 컴퓨터에 설치된 MySQL이 3306 포트를 먼저 쓰고 있었다.
