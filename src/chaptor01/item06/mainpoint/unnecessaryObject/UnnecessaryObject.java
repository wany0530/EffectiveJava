package chaptor01.item06.mainpoint.unnecessaryObject;


/**
 * 아이템6. 불필요한 객체 생성을 피하라.
 *
 * TODO isRomanNumeral()의 정규식을 Pattern 상수로 캐싱하기
 * TODO sum()의 Long을 long으로 바꾸기
 * TODO 바꾸기 전후의 실행 시간 비교하기
 * TODO new String("")과 문자열 리터럴의 차이 확인하기
 */
public class UnnecessaryObject
{
    // 호출할 때마다 Pattern 인스턴스가 새로 만들어진다.
    static boolean isRomanNumeral(String s)
    {
        return s.matches("^(?=.)M*(C[MD]|D?C{0,3})(X[CL]|L?X{0,3})(I[XV]|V?I{0,3})$");
    }

    // 오토박싱 때문에 Long 인스턴스가 계속 만들어진다.
    private static long sum()
    {
        Long sum = 0L;
        for (long i = 0; i <= Integer.MAX_VALUE / 100; i++)
        {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args)
    {
        long start = System.nanoTime();
        for (int i = 0; i < 100_000; i++)
        {
            isRomanNumeral("MCMLXXVI");
        }
        System.out.println("isRomanNumeral : " + (System.nanoTime() - start) / 1_000_000 + "ms");

        start = System.nanoTime();
        System.out.println(sum());
        System.out.println("sum : " + (System.nanoTime() - start) / 1_000_000 + "ms");
    }
}
