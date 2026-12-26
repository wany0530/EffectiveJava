package chaptor01.item03.contents.reflectionAttack;


/**
 * 싱글턴 단점 : 리플렉션으로 private 생성자를 호출할 수 있다.
 *
 * TODO getDeclaredConstructor() + setAccessible(true)로 두번째 인스턴스 만들기
 * TODO INSTANCE와 == 비교하기
 * TODO 생성자에서 두번째 생성을 막는 방어 코드 작성하기
 */
public class SingletonReflection
{
    public static final SingletonReflection INSTANCE = new SingletonReflection();

    private SingletonReflection() {}

    public static void main(String[] args)
    {
        // TODO 리플렉션으로 생성자 호출해보기
    }
}
