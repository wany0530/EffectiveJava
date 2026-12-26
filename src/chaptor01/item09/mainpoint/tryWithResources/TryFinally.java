package chaptor01.item09.mainpoint.tryWithResources;


/**
 * 아이템9. try-finally보다는 try-with-resources를 사용하라.
 *
 * TODO BadResource가 AutoCloseable을 구현하고 try-with-resources로 바꾸기
 * TODO getSuppressed()로 숨겨진 예외 확인하기
 * TODO 자원이 2개일 때 두 방식의 코드 비교하기
 * TODO try-with-resources에 catch 절 함께 사용해보기
 */
public class TryFinally
{
    static void use()
    {
        BadResource resource = new BadResource();
        try
        {
            resource.read();
        }
        finally
        {
            resource.close();
        }
    }

    public static void main(String[] args)
    {
        try
        {
            use();
        }
        catch (IllegalStateException e)
        {
            // close()의 예외가 read()의 예외를 덮어버린다.
            System.out.println(e.getMessage());
        }
    }
}

class BadResource
{
    public void read()
    {
        throw new IllegalStateException("read 실패");
    }

    public void close()
    {
        throw new IllegalStateException("close 실패");
    }
}
