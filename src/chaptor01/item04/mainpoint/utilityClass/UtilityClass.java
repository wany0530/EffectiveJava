package chaptor01.item04.mainpoint.utilityClass;


/**
 * 아이템4. 인스턴스화를 막으려거든 private 생성자를 사용하라.
 *
 * TODO private 생성자로 인스턴스화 막기 (main의 new가 컴파일 에러가 되는지 확인)
 * TODO 추상 클래스로 만드는 것으로는 막을 수 없는 이유 정리
 * TODO private 생성자를 두면 상속도 막히는 이유 정리
 */
public class UtilityClass
{
    public static String hello()
    {
        return "hello";
    }

    public static void main(String[] args)
    {
        // 정적 메서드만 있는데도 인스턴스가 만들어진다.
        UtilityClass utilityClass = new UtilityClass();
        System.out.println(utilityClass);
        System.out.println(UtilityClass.hello());
    }
}
