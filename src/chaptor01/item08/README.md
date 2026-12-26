# 아이템 8. finalizer와 cleaner 사용을 피하라

## 핵심
finalizer와 cleaner는 **언제 실행될지, 실행되기는 할지 보장되지 않는다.** 자원 정리는 `AutoCloseable`로 한다.

## 내용
- 실행 시점을 알 수 없으므로 파일 닫기처럼 시점이 중요한 작업에 쓰면 안 된다.
- 상태를 영구적으로 바꾸는 작업(예: 락 해제)도 맡기면 안 된다.
- 객체 정리 비용이 크게 늘어난다.
- finalizer는 **finalizer 공격**에 노출된다. 클래스를 `final`로 하거나 빈 `final finalize()`를 선언해 막는다.
- cleaner(Java 9+)는 finalizer보다 덜 위험하지만 여전히 예측할 수 없다.

### 그래도 쓰는 경우
- `close()`를 잊었을 때를 대비한 안전망
- 네이티브 피어처럼 GC가 알 수 없는 자원 회수

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/finalizer` | `finalize()`에 의존하는 클래스 (TODO) |
| `contents/finalizerAttack` | finalizer 공격과 방어 |
