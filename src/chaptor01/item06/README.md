# 아이템 6. 불필요한 객체 생성을 피하라

## 핵심
똑같은 기능의 객체는 매번 만들지 말고 **재사용**한다. 특히 비싼 객체와 오토박싱을 조심한다.

## 내용
- `new String("bikini")`는 매번 새 객체를 만든다. `"bikini"` 리터럴을 사용한다.
- 생성자 대신 정적 팩터리를 쓴다. 예: `Boolean.valueOf(String)`
- `String.matches`는 호출할 때마다 `Pattern`을 만든다. 반복 사용하면 `static final Pattern`으로 캐싱한다.
- 오토박싱은 눈에 띄지 않게 객체를 만든다. 박싱 타입보다 **기본 타입**을 사용한다.
- "객체 생성은 무조건 피하라"는 뜻이 아니다. 작은 객체 생성은 저렴하고, 섣부른 객체 풀은 오히려 해롭다.
- 방어적 복사가 필요한 상황(아이템 50)에서는 재사용하면 안 된다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/unnecessaryObject` | 정규식 반복 호출, `Long` 합계 (TODO) |
| `contents/autoboxing` | `Integer` 캐시, null 언박싱 |
