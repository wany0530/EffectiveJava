package chaptor02.item12.mainpoint.toStringMethod;


/**
 * 아이템12. toString을 항상 재정의하라.
 *
 * TODO toString 재정의하기
 * TODO 포맷을 명시할지 결정하고 그 의도를 주석으로 남기기
 * TODO toString에 담은 값을 얻을 수 있는 getter 제공하기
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

    public static void main(String[] args)
    {
        // 클래스이름@16진수해시코드 형태라 어떤 번호인지 알 수 없다.
        System.out.println(new PhoneNumber(707, 867, 5309));
    }
}
