package chaptor01.item04.contents.utilityClasses;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 유틸리티 클래스 : 정적 메서드와 정적 필드만 모아둔 클래스
 *
 * 1. JDK의 예 : java.lang.Math, java.util.Arrays, java.util.Collections, java.util.Objects
 * 2. 인스턴스를 만들 이유가 없으므로 private 생성자로 막는다.
 * 3. 생성자 안에서 AssertionError를 던지면 클래스 내부에서의 실수나 리플렉션 호출도 막을 수 있다.
 */
public class UtilityClasses
{
    public static void main(String[] args) throws NoSuchMethodException, IllegalAccessException, InstantiationException
    {
        // Arrays : 배열을 다루는 메서드 모음
        int[] numbers = {3, 1, 2};
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));

        // Collections : 컬렉션을 다루는 메서드 모음
        List<String> names = new ArrayList<>(Arrays.asList("b", "a"));
        Collections.sort(names);
        System.out.println(Collections.unmodifiableList(names));

        // Objects : null에 안전한 메서드 모음
        System.out.println(Objects.equals(null, "a"));

        // private 생성자를 리플렉션으로 호출해도 예외가 발생한다.
        Constructor<StringUtils> constructor = StringUtils.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        try
        {
            constructor.newInstance();
        }
        catch (InvocationTargetException e)
        {
            System.out.println("생성 실패 : " + e.getCause().getMessage());
        }
    }
}

final class StringUtils
{
    // 인스턴스화 방지
    private StringUtils()
    {
        throw new AssertionError("인스턴스를 만들 수 없습니다.");
    }

    static boolean isBlank(String s)
    {
        return s == null || s.trim().isEmpty();
    }
}
