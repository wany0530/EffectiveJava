package chaptor02.item12.contents.formatAndParse;


/**
 * toString의 포맷
 *
 * 1. 포맷을 명시하면 사람이 읽기 쉽고, 저장하거나 다시 객체로 만들 수 있다.
 *    이때는 문자열을 받는 정적 팩터리를 함께 제공하는 것이 좋다.
 * 2. 한번 명시한 포맷은 바꾸기 어렵다. 누군가 그 문자열을 파싱하고 있을 수 있다.
 * 3. 비밀번호처럼 민감한 정보는 toString에 그대로 담지 않는다.
 */
public class FormatAndParse
{
    public static void main(String[] args)
    {
        Phone phone = Phone.parse("707-867-5309");
        System.out.println(phone);
        System.out.println(Phone.parse(phone.toString()));

        System.out.println(new LoginUser("kim", "secret123"));
    }
}

class Phone
{
    private final int areaCode;
    private final int prefix;
    private final int lineNum;

    private Phone(int areaCode, int prefix, int lineNum)
    {
        this.areaCode = areaCode;
        this.prefix = prefix;
        this.lineNum = lineNum;
    }

    static Phone parse(String s)
    {
        if (!s.matches("\\d{3}-\\d{3}-\\d{4}"))
        {
            throw new IllegalArgumentException("XXX-YYY-ZZZZ 형식이 아닙니다 : " + s);
        }
        String[] parts = s.split("-");
        return new Phone(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }

    /**
     * 전화번호를 "XXX-YYY-ZZZZ" 형식으로 반환한다.
     */
    @Override
    public String toString()
    {
        return String.format("%03d-%03d-%04d", areaCode, prefix, lineNum);
    }
}

class LoginUser
{
    private final String name;
    private final String password;

    LoginUser(String name, String password)
    {
        this.name = name;
        this.password = password;
    }

    @Override
    public String toString()
    {
        return "LoginUser{name=" + name + ", password=****}";
    }
}
