# 아이템 9. try-finally보다는 try-with-resources를 사용하라

## 핵심
닫아야 하는 자원은 **try-with-resources**로 다룬다. 코드가 짧아지고 예외 정보도 잃지 않는다.

## 내용
- try-finally는 자원이 늘수록 중첩되어 읽기 어렵고 실수하기 쉽다.
- 본문과 `close()`가 모두 예외를 던지면 try-finally에서는 **첫 번째 예외가 사라져** 원인을 찾기 어렵다.
- try-with-resources는 본문의 예외를 전달하고, `close()`의 예외는 억제된 예외로 담는다. `getSuppressed()`로 확인한다.
- 사용하려면 자원이 `AutoCloseable`을 구현해야 한다.
- catch 절을 함께 써서 try를 중첩하지 않고 예외를 처리할 수 있다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/tryWithResources` | 첫 예외가 가려지는 try-finally (TODO) |
| `contents/suppressedException` | 억제된 예외, 자원이 닫히는 순서 |
