package chaptor01.item07.contents.weakReference;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * GC와 참조의 종류
 *
 * 1. GC는 더 이상 도달할 수 없는(unreachable) 객체를 회수한다.
 * 2. 강한 참조 : 일반적인 참조. 참조가 남아 있으면 회수하지 않는다.
 * 3. 약한 참조(WeakReference) : 약한 참조만 남은 객체는 다음 GC 때 회수될 수 있다.
 * 4. WeakHashMap : 키를 약한 참조로 가진다. 키를 밖에서 더 이상 참조하지 않으면 엔트리가 사라진다.
 *    캐시의 수명을 "키를 참조하는 동안"으로 하고 싶을 때만 유용하다.
 *    문자열 리터럴이나 작은 Integer를 키로 쓰면 JVM이 계속 참조하므로 사라지지 않는다.
 *
 * System.gc()는 요청일 뿐이라 출력 결과는 환경에 따라 다를 수 있다.
 */
public class WeakReferenceExample
{
    public static void main(String[] args)
    {
        Object strong = new Object();
        WeakReference<Object> weak = new WeakReference<>(strong);

        System.gc();
        System.out.println("강한 참조가 있을 때 : " + (weak.get() != null));

        strong = null;
        System.gc();
        System.out.println("강한 참조를 끊은 뒤 : " + (weak.get() != null));

        Map<Object, String> cache = new WeakHashMap<>();
        Object key = new Object();
        cache.put(key, "value");
        System.out.println("캐시 크기 : " + cache.size());

        key = null;
        System.gc();
        // 엔트리 정리는 GC 직후가 아닐 수 있어서 잠시 기다린다.
        for (int i = 0; i < 100 && !cache.isEmpty(); i++)
        {
            Thread.yield();
            System.gc();
        }
        System.out.println("키 참조를 끊은 뒤 : " + cache.size());
    }
}
