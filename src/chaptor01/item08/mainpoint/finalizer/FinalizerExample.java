package chaptor01.item08.mainpoint.finalizer;


/**
 * 아이템8. finalizer와 cleaner 사용을 피하라.
 *
 * TODO finalize()의 실행 시점과 실행 여부가 보장되지 않는 것을 확인하기
 * TODO AutoCloseable을 구현해서 close()로 정리하기
 * TODO finalizer 공격과 방어 방법 정리하기
 * TODO 안전망으로 사용하는 경우 정리하기 (cleaner는 Java 9부터라 여기서는 코드 없이 정리)
 */
public class FinalizerExample
{
    @Override
    protected void finalize() throws Throwable
    {
        System.out.println("자원 정리");
    }

    public static void main(String[] args)
    {
        new FinalizerExample();
        System.gc(); // 요청일 뿐이라 "자원 정리"가 출력되지 않을 수 있다.
        System.out.println("main 종료");
    }
}
