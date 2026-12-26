package chaptor02.item10.mainpoint.equalsMethod;

import java.util.Objects;

/**
 * 아이템10. equals는 일반 규약을 지켜 재정의하라.
 *
 * TODO 대칭성이 깨지지 않도록 equals 고치기 (String과의 비교 제거)
 * TODO equals의 5가지 규약 정리하기 (반사성, 대칭성, 추이성, 일관성, null-아님)
 * TODO 좋은 equals를 작성하는 순서 정리하기
 * TODO hashCode도 함께 재정의하기 (아이템11)
 */
public class CaseInsensitiveString
{
    private final String s;

    public CaseInsensitiveString(String s)
    {
        this.s = Objects.requireNonNull(s);
    }

    @Override
    public boolean equals(Object o)
    {
        if (o instanceof CaseInsensitiveString)
        {
            return s.equalsIgnoreCase(((CaseInsensitiveString) o).s);
        }
        if (o instanceof String) // String은 CaseInsensitiveString을 모르기 때문에 한쪽 방향만 성립한다.
        {
            return s.equalsIgnoreCase((String) o);
        }
        return false;
    }

    public static void main(String[] args)
    {
        CaseInsensitiveString cis = new CaseInsensitiveString("Polish");
        String s = "polish";

        System.out.println("cis.equals(s) : " + cis.equals(s));
        System.out.println("s.equals(cis) : " + s.equals(cis));
    }
}
