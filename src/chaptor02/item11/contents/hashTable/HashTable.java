package chaptor02.item11.contents.hashTable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 해시 테이블의 동작
 *
 * 1. HashMap은 hashCode()로 버킷을 고른 다음, 같은 버킷 안에서 equals()로 찾는다.
 * 2. 서로 다른 키가 같은 버킷에 들어가는 것이 "충돌"이다.
 * 3. 모든 객체가 같은 해시코드를 반환해도 규약 위반은 아니지만, 한 버킷에 몰려 느려진다.
 *    (Java 8부터는 충돌이 많으면 버킷을 트리로 바꿔 완화한다)
 * 4. 해시에 사용하는 필드가 바뀌면 넣어둔 객체를 찾지 못한다. 키는 불변으로 만든다.
 */
public class HashTable
{
    public static void main(String[] args)
    {
        System.out.println("좋은 hashCode의 equals 호출 수 : " + countEquals(false));
        System.out.println("상수 hashCode의 equals 호출 수 : " + countEquals(true));

        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey(1);
        map.put(key, "value");

        key.id = 2;
        System.out.println("키를 바꾼 뒤 : " + map.get(key)); // null
        System.out.println("크기는 그대로 : " + map.size()); // 1
    }

    private static int countEquals(boolean constantHash)
    {
        Map<Key, Integer> map = new HashMap<>();
        for (int i = 0; i < 1000; i++)
        {
            map.put(new Key(i, constantHash), i);
        }

        Key.equalsCount = 0;
        for (int i = 0; i < 1000; i++)
        {
            map.get(new Key(i, constantHash));
        }
        return Key.equalsCount;
    }
}

class Key
{
    static int equalsCount;

    private final int id;
    private final boolean constantHash;

    Key(int id, boolean constantHash)
    {
        this.id = id;
        this.constantHash = constantHash;
    }

    @Override
    public boolean equals(Object o)
    {
        equalsCount++;
        return o instanceof Key && ((Key) o).id == id;
    }

    @Override
    public int hashCode()
    {
        return constantHash ? 42 : Integer.hashCode(id);
    }
}

class MutableKey
{
    int id;

    MutableKey(int id)
    {
        this.id = id;
    }

    @Override
    public boolean equals(Object o)
    {
        return o instanceof MutableKey && ((MutableKey) o).id == id;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id);
    }
}
