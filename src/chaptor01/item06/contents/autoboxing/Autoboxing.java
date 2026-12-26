package chaptor01.item06.contents.autoboxing;


/**
 * 오토박싱 : 기본 타입(long)과 박싱 타입(Long)을 자바가 자동으로 변환해주는 것
 *
 * 1. 의미상으로는 비슷하지만 성능은 다르다. 박싱 타입은 객체이므로 새로 만들어질 수 있다.
 * 2. Integer.valueOf()는 -128 ~ 127 값을 캐싱해서 재사용한다. 그 밖의 값은 보통 새 객체가 된다.
 * 3. 따라서 박싱 타입의 값 비교는 == 이 아니라 equals()를 사용한다.
 * 4. 박싱 타입은 null이 될 수 있어서, 언박싱할 때 NullPointerException이 발생할 수 있다.
 */
public class Autoboxing
{
    public static void main(String[] args)
    {
        Integer a = 127;
        Integer b = 127;
        System.out.println(a == b); // true : 캐싱된 같은 객체

        Integer c = 128;
        Integer d = 128;
        System.out.println(c == d); // false : 서로 다른 객체 (JVM 기본 설정 기준)
        System.out.println(c.equals(d)); // true

        Integer nothing = null;
        try
        {
            int value = nothing;
            System.out.println(value);
        }
        catch (NullPointerException e)
        {
            System.out.println("null 언박싱 : NullPointerException");
        }
    }
}
