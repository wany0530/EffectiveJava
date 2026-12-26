package chaptor01.item07.mainpoint.memoryLeak;

import java.util.Arrays;
import java.util.EmptyStackException;

/**
 * 아이템7. 다 쓴 객체 참조를 해제하라.
 *
 * TODO pop()에서 다 쓴 참조 해제하기
 * TODO 캐시에서의 메모리 누수 정리하기 (WeakHashMap)
 * TODO 리스너, 콜백에서의 메모리 누수 정리하기
 */
public class Stack
{
    private Object[] elements = new Object[16];
    private int size = 0;

    public void push(Object e)
    {
        ensureCapacity();
        elements[size++] = e;
    }

    public Object pop()
    {
        if (size == 0)
        {
            throw new EmptyStackException();
        }
        return elements[--size]; // 꺼낸 객체의 참조가 배열에 그대로 남는다.
    }

    private void ensureCapacity()
    {
        if (elements.length == size)
        {
            elements = Arrays.copyOf(elements, 2 * size + 1);
        }
    }

    public static void main(String[] args)
    {
        Stack stack = new Stack();
        stack.push("다 쓴 객체");
        stack.pop();

        System.out.println("pop 이후에도 남은 참조 : " + stack.elements[0]);
    }
}
