package chaptor02.item13.mainpoint.cloneMethod;

import java.util.Arrays;
import java.util.EmptyStackException;

/**
 * 아이템13. clone 재정의는 주의해서 진행하라.
 *
 * TODO clone에서 elements 배열도 복제하기
 * TODO elements가 final이면 생기는 문제 확인하기
 * TODO Cloneable 인터페이스와 clone 규약 정리하기
 */
public class Stack implements Cloneable
{
    private Object[] elements = new Object[16];
    private int size = 0;

    public void push(Object e)
    {
        if (elements.length == size)
        {
            elements = Arrays.copyOf(elements, 2 * size + 1);
        }
        elements[size++] = e;
    }

    public Object pop()
    {
        if (size == 0)
        {
            throw new EmptyStackException();
        }
        Object result = elements[--size];
        elements[size] = null;
        return result;
    }

    @Override
    public Stack clone()
    {
        try
        {
            return (Stack) super.clone(); // 배열은 복사되지 않고 원본과 공유된다.
        }
        catch (CloneNotSupportedException e)
        {
            throw new AssertionError();
        }
    }

    public static void main(String[] args)
    {
        Stack original = new Stack();
        original.push("a");
        original.push("b");

        Stack copy = original.clone();
        original.pop();
        original.push("c");

        System.out.println("복제본에서 꺼낸 값 : " + copy.pop()); // b가 아니라 c
    }
}
