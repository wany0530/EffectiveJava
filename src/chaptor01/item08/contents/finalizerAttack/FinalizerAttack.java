package chaptor01.item08.contents.finalizerAttack;


/**
 * finalizer 공격
 *
 * 1. 생성자에서 예외가 발생해도 객체는 이미 메모리에 만들어져 있다.
 * 2. 하위 클래스가 finalize()를 재정의하면, GC가 그 만들다 만 객체의 finalize()를 호출한다.
 * 3. finalize() 안에서 this를 정적 필드에 저장하면, 검증에 실패한 객체를 계속 사용할 수 있다.
 *
 * 방어
 * - 클래스를 final로 선언한다. (하위 클래스를 만들 수 없다)
 * - final이 아니어야 한다면, 아무 일도 하지 않는 finalize()를 final로 선언한다.
 */
public class FinalizerAttack
{
    public static void main(String[] args) throws InterruptedException
    {
        try
        {
            new Attacker("해커");
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("생성 실패 : " + e.getMessage());
        }

        for (int i = 0; i < 50 && Attacker.stolen == null; i++)
        {
            System.gc();
            System.runFinalization();
            Thread.sleep(10);
        }

        if (Attacker.stolen != null)
        {
            Attacker.stolen.transfer(); // 검증에 실패했던 객체인데도 동작한다.
        }
    }
}

class Account
{
    Account(String owner)
    {
        if ("해커".equals(owner))
        {
            throw new IllegalArgumentException(owner + "는 계좌를 만들 수 없습니다.");
        }
    }

    void transfer()
    {
        System.out.println("송금 실행");
    }

    // 방어하려면 아래 주석을 해제한다. Attacker의 finalize() 재정의가 컴파일 에러가 된다.
//    @Override
//    protected final void finalize() {}
}

class Attacker extends Account
{
    static Account stolen;

    Attacker(String owner)
    {
        super(owner);
    }

    @Override
    protected void finalize()
    {
        stolen = this;
    }
}
