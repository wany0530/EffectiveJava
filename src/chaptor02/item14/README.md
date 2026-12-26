# 아이템 14. Comparable을 구현할지 고려하라

## 핵심
순서가 있는 값 클래스라면 **Comparable을 구현**한다. 정렬, 검색, `TreeSet`, `TreeMap`을 바로 사용할 수 있다.

## 내용
- `compareTo`는 작으면 음수, 같으면 0, 크면 양수를 반환한다.
- 대칭성, 추이성을 지켜야 하고, `compareTo == 0`과 `equals`의 결과가 같은 것이 권장된다.
- `<`, `>`, 뺄셈 대신 `Integer.compare`, `Double.compare` 같은 정적 메서드를 사용한다.
- 뺄셈은 오버플로나 부동소수점 오차가 생길 수 있다.
- 필드가 여러 개면 중요한 것부터 비교한다. Java 8에서는 `Comparator.comparing(...).thenComparing(...)`을 쓸 수 있다.
- 구체 클래스를 확장하면서 값을 추가하면 규약을 지킬 수 없으므로 컴포지션을 사용한다. (아이템 10)

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/comparableMethod` | 뺄셈 비교의 오버플로 (TODO) |
| `contents/comparatorExample` | 비교자 체이닝, `BigDecimal`의 equals와 compareTo |
