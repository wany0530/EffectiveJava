package chaptor02.item13.contents.copyConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.Set;

/**
 * 복사 생성자와 복사 팩터리
 *
 * 1. 얕은 복사 : 객체만 새로 만들고 내부의 참조는 공유한다.
 * 2. 깊은 복사 : 내부의 가변 객체까지 새로 만든다.
 * 3. 복사 생성자/팩터리는 Cloneable 규약, 형변환, checked exception이 필요 없고 final 필드도 그대로 쓸 수 있다.
 * 4. 인터페이스 타입을 받을 수 있어서 구현 타입을 바꿔 복사할 수 있다. (HashSet -> TreeSet)
 * 5. 배열은 clone()으로 복사하는 것이 적절하다.
 */
public class CopyConstructor
{
    public static void main(String[] args)
    {
        Team original = new Team("A");
        original.add("kim");

        Team shallow = original.shallowCopy();
        Team deep = new Team(original); // 복사 생성자

        original.add("lee");

        System.out.println("얕은 복사 : " + shallow.members()); // [kim, lee]
        System.out.println("깊은 복사 : " + deep.members()); // [kim]

        Set<String> hashSet = new HashSet<>();
        hashSet.add("b");
        hashSet.add("a");
        System.out.println(new TreeSet<>(hashSet)); // [a, b]
    }
}

class Team
{
    private final String name;
    private final List<String> members;

    Team(String name)
    {
        this(name, new ArrayList<>());
    }

    // 복사 생성자
    Team(Team other)
    {
        this(other.name, new ArrayList<>(other.members));
    }

    private Team(String name, List<String> members)
    {
        this.name = name;
        this.members = members;
    }

    Team shallowCopy()
    {
        return new Team(name, members);
    }

    void add(String member)
    {
        members.add(member);
    }

    List<String> members()
    {
        return members;
    }
}
