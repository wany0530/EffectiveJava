package chaptor02.item11.mainpoint.hashCodeMethod;

import java.util.HashMap;
import java.util.Map;

/**
 * 아이템11. equals를 재정의하려거든 hashCode도 재정의하라.
 *
 * TODO hashCode 재정의하기 (31 * result + ...)
 * TODO Objects.hash()를 사용한 방식과 비교하기
 * TODO 불변 객체에서 해시코드를 캐싱해보기 (지연 초기화)
 */
public class PhoneNumber
{
    private final int areaCode;
    private final int prefix;
    private final int lineNum;

    public PhoneNumber(int areaCode, int prefix, int lineNum)
    {
        this.areaCode = areaCode;
        this.prefix = prefix;
        this.lineNum = lineNum;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == this)
        {
            return true;
        }
        if (!(o instanceof PhoneNumber))
        {
            return false;
        }
        PhoneNumber pn = (PhoneNumber) o;
        return pn.lineNum == lineNum && pn.prefix == prefix && pn.areaCode == areaCode;
    }

    public static void main(String[] args)
    {
        Map<PhoneNumber, String> map = new HashMap<>();
        map.put(new PhoneNumber(707, 867, 5309), "제니");

        // equals는 같지만 hashCode가 달라서 찾지 못한다.
        System.out.println(map.get(new PhoneNumber(707, 867, 5309)));
    }
}
