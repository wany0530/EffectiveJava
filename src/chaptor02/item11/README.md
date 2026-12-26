# 아이템 11. equals를 재정의하려거든 hashCode도 재정의하라

## 핵심
**equals가 같다고 한 두 객체는 hashCode도 같아야** `HashMap`, `HashSet`이 정상 동작한다.

## 내용
- equals가 같으면 hashCode는 반드시 같아야 한다.
- equals가 달라도 hashCode가 같을 수는 있다. 다만 다를수록 성능이 좋다.
- equals에 사용한 필드는 모두 해시 계산에 사용하고, 사용하지 않은 필드는 넣지 않는다.
- 기본 방식: `int result = Integer.hashCode(a); result = 31 * result + Integer.hashCode(b);`
- `Objects.hash()`는 간단하지만 배열 생성과 박싱 때문에 상대적으로 느리다.
- 불변 객체에서 계산 비용이 크면 해시코드를 캐싱할 수 있다.
- 성능을 높이려고 핵심 필드를 빼면 안 된다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/hashCodeMethod` | hashCode가 없어 `HashMap`에서 못 찾는 문제 (TODO) |
| `contents/hashTable` | 버킷 충돌, 가변 키 |
