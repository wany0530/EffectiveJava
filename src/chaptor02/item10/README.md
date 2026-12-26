# 아이템 10. equals는 일반 규약을 지켜 재정의하라

## 핵심
꼭 필요할 때만 재정의하고, 재정의한다면 **5가지 규약**을 지킨다.

## 내용
### 재정의하지 않아도 되는 경우
- 인스턴스가 본질적으로 고유하다. (예: `Thread`)
- 논리적 동치성을 검사할 일이 없다.
- 상위 클래스의 equals가 하위 클래스에도 맞다.
- private 또는 package-private 클래스이고 equals를 호출할 일이 없다.

### 규약 (null이 아닌 값에 대해)
| 규약 | 의미 |
|---|---|
| 반사성 | `x.equals(x)`는 true |
| 대칭성 | `x.equals(y)`와 `y.equals(x)`의 결과가 같다 |
| 추이성 | x=y이고 y=z이면 x=z |
| 일관성 | 값이 바뀌지 않으면 결과도 같다 |
| null-아님 | `x.equals(null)`은 false |

### 작성 순서
1. `==`로 자기 자신인지 확인
2. `instanceof`로 타입 확인
3. 형변환
4. 핵심 필드 비교 (`float`, `double`은 `compare`, 배열은 `Arrays.equals`)

equals를 재정의하면 **hashCode도 반드시 재정의**하고, 매개변수 타입은 `Object`로 둔다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/equalsMethod` | 대칭성이 깨진 equals (TODO) |
| `contents/inheritanceAndEquals` | 상속에서 추이성이 깨지는 문제와 컴포지션 |
