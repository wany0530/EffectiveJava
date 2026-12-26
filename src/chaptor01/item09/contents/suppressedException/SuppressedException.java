package chaptor01.item09.contents.suppressedException;


/**
 * 억제된 예외(suppressed exception)
 *
 * 1. try-with-resources에서 본문과 close()가 모두 예외를 던지면, 본문의 예외가 전달되고
 *    close()의 예외는 그 안에 "억제된 예외"로 담긴다. getSuppressed()로 꺼낸다. (Java 7)
 * 2. 자원은 선언의 역순으로 닫힌다.
 * 3. catch 절은 자원이 모두 닫힌 뒤에 실행된다.
 */
public class SuppressedException
{
    public static void main(String[] args)
    {
        try (Resource first = new Resource("first"); Resource second = new Resource("second"))
        {
            throw new IllegalStateException("본문 실패");
        }
        catch (IllegalStateException e)
        {
            System.out.println("전달된 예외 : " + e.getMessage());
            for (Throwable suppressed : e.getSuppressed())
            {
                System.out.println("억제된 예외 : " + suppressed.getMessage());
            }
        }
    }
}

class Resource implements AutoCloseable
{
    private final String name;

    Resource(String name)
    {
        this.name = name;
    }

    @Override
    public void close()
    {
        throw new IllegalStateException(name + " close 실패");
    }
}
