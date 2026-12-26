package chaptor02.item14.contents.comparatorExample;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Comparator와 compareTo
 *
 * 1. Comparable은 타입의 "자연 순서", Comparator는 상황에 따른 순서를 정의한다.
 * 2. Java 8의 comparing, thenComparing으로 비교자를 체이닝해서 만들 수 있다.
 * 3. compareTo가 0인 것과 equals가 true인 것은 같게 하는 것이 권장된다.
 *    BigDecimal은 다르다. 1.0과 1.00은 equals로는 다르고 compareTo로는 같다.
 *    HashSet은 equals를, TreeSet은 compareTo를 사용하므로 결과가 달라진다.
 */
public class ComparatorExample
{
    public static void main(String[] args)
    {
        List<Member> members = new ArrayList<>(Arrays.asList(
                new Member("lee", 30), new Member("kim", 30), new Member("park", 20)));

        members.sort(Comparator.comparingInt((Member m) -> m.age).thenComparing(m -> m.name));
        System.out.println(members); // [park(20), kim(30), lee(30)]

        Set<BigDecimal> hashSet = new HashSet<>();
        Set<BigDecimal> treeSet = new TreeSet<>();
        for (String s : new String[]{"1.0", "1.00"})
        {
            hashSet.add(new BigDecimal(s));
            treeSet.add(new BigDecimal(s));
        }
        System.out.println("HashSet 크기 : " + hashSet.size()); // 2
        System.out.println("TreeSet 크기 : " + treeSet.size()); // 1
    }
}

class Member
{
    final String name;
    final int age;

    Member(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString()
    {
        return name + "(" + age + ")";
    }
}
