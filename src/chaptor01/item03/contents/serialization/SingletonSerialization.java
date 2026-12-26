package chaptor01.item03.contents.serialization;

import java.io.Serializable;

/**
 * 싱글턴 단점 : 역직렬화 할 때 새로운 인스턴스가 생길 수 있다.
 *
 * TODO 직렬화 후 역직렬화해서 INSTANCE와 == 비교하기
 * TODO readResolve() 메서드로 방어하기
 */
public class SingletonSerialization implements Serializable
{
    public static final SingletonSerialization INSTANCE = new SingletonSerialization();

    private SingletonSerialization() {}

    public static void main(String[] args)
    {
        // TODO ObjectOutputStream / ObjectInputStream으로 확인해보기
    }
}
