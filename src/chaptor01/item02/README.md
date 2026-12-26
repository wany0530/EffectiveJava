# 아이템 2. 생성자에 매개변수가 많다면 빌더를 고려하라

## 핵심
선택 매개변수가 많으면 **빌더**를 쓴다. 생성자처럼 안전하고, 자바빈즈처럼 읽기 쉽다.

## 내용
| 방식 | 장점 | 문제 |
|---|---|---|
| 점층적 생성자 | 불변 객체를 만들 수 있다 | 매개변수가 늘수록 읽기 어렵고 순서를 헷갈린다 |
| 자바빈즈(setter) | 읽기 쉽다 | 객체가 완성되기 전 일관성이 깨지고, 불변으로 만들 수 없다 |
| 빌더 | 읽기 쉽고 불변 객체를 만들 수 있다 | 빌더 객체를 따로 만들어야 하고 코드가 길다 |

- 필수 값은 빌더의 생성자로, 선택 값은 메서드 체이닝으로 받고 `build()`로 완성한다.
- 잘못된 값은 `build()`나 생성자에서 검사해 `IllegalArgumentException`을 던진다.
- 계층적으로 설계한 클래스에서는 `Builder<T extends Builder<T>>`와 `self()`를 사용하면 하위 빌더에서도 체이닝이 이어진다.
- 매개변수가 4개 이상이거나 앞으로 늘어날 것 같을 때 효과가 크다.

## 예제
| 위치 | 내용 |
|---|---|
| `mainpoint/constructAndJavaBeans` | 점층적 생성자, 자바빈즈 |
| `mainpoint/builder/eduVersion` | 책 방식의 빌더 |
| `mainpoint/builder/blogVersion` | GoF 빌더 패턴 (디렉터 사용) |
| `mainpoint/layeredBuilder` | 계층적 빌더 (피자) |
| `contents/builder` | 빌더 적용 전후 비교 |
| `contents/javaBean` | 자바빈 규약 |
| `contents/varargs` | 가변인수 |
| `contents/illegalArgumentException` | checked, unchecked 예외 |
