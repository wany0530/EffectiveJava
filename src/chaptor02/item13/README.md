# 아이템 13. clone 재정의는 주의해서 진행하라

## 핵심
새 코드라면 clone 대신 **복사 생성자나 복사 팩터리**를 사용한다. 배열 복사만은 clone이 적절하다.

## 내용
- `Cloneable`에는 메서드가 없다. `Object.clone()`의 동작 방식만 바꾸는 특이한 인터페이스다.
- 구현하지 않고 `super.clone()`을 호출하면 `CloneNotSupportedException`이 발생한다.
- clone은 생성자를 호출하지 않고 객체를 만든다.
- `super.clone()`으로 시작하고, 가변 객체 필드는 따로 복제한다. (깊은 복사)
- 가변 객체를 가리키는 필드가 `final`이면 다시 대입할 수 없어 복제가 어렵다.
- 재정의할 때는 public으로, 반환 타입은 자신의 타입으로 하고, checked exception은 선언하지 않는다.
- 생성자처럼 clone 안에서 재정의할 수 있는 메서드를 호출하지 않는다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/cloneMethod` | 배열을 공유하는 clone (TODO) |
| `contents/copyConstructor` | 얕은 복사와 깊은 복사, 복사 생성자 |
