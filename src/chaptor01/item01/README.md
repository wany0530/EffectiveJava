# 아이템 1. 생성자 대신 정적 팩터리 메서드를 고려하라

## 핵심
객체를 만드는 창구를 **이름 있는 정적 메서드**로 두면, 무엇을 어떻게 반환할지 클래스가 정할 수 있다.

## 내용
정적 팩터리 메서드는 클래스의 인스턴스를 반환하는 static 메서드다. (GoF의 팩터리 메서드 패턴과는 다르다.)

### 장점
1. **이름을 가질 수 있다.** 시그니처가 같은 생성자는 두 개 만들 수 없지만, 이름이 다른 메서드는 가능하다.
2. **호출할 때마다 새 인스턴스를 만들지 않아도 된다.** 예: `Boolean.valueOf(boolean)`
3. **반환 타입의 하위 타입 객체를 반환할 수 있다.** 구현 클래스를 숨기고 인터페이스만 드러낸다.
4. **매개변수에 따라 다른 클래스의 객체를 반환할 수 있다.**
5. **작성하는 시점에는 반환할 객체의 클래스가 없어도 된다.** 예: JDBC, `ServiceLoader`

### 단점
- 정적 팩터리만 제공하면(생성자가 private) 상속할 수 없다.
- 생성자처럼 API 문서에서 눈에 띄지 않는다. `of`, `from`, `valueOf`, `getInstance`, `newInstance` 같은 이름 규약을 따르면 낫다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/staticFactoryMethod01` | 장점 1: 이름 |
| `mainpoint/staticFactoryMethod02` | 장점 2: 인스턴스 재사용 |
| `mainpoint/staticFactoryMethod03_04` | 장점 3, 4: 하위 타입 반환 |
| `mainpoint/staticFactoryMethod05` | 장점 5: 서비스 제공자 |
| `contents/enumeration` | 열거 타입 |
| `contents/flyweightpattern` | 플라이웨이트 패턴 (인스턴스 공유) |
| `contents/reflect` | 리플렉션 |
