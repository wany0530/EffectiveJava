package chaptor02.item14.mainpoint.comparableMethod;

import java.util.Arrays;

/**
 * 아이템14. Comparable을 구현할지 고려하라.
 *
 * TODO 뺄셈 대신 Integer.compare()로 바꾸기
 * TODO 필드를 하나 추가해서 중요한 필드부터 차례로 비교하기
 * TODO compareTo 규약 정리하기
 */
public class Score implements Comparable<Score>
{
    private final int value;

    public Score(int value)
    {
        this.value = value;
    }

    @Override
    public int compareTo(Score other)
    {
        return value - other.value; // 값의 차이가 int 범위를 넘으면 부호가 뒤집힌다.
    }

    @Override
    public String toString()
    {
        return String.valueOf(value);
    }

    public static void main(String[] args)
    {
        Score[] scores = {new Score(2_000_000_000), new Score(-2_000_000_000), new Score(0)};
        Arrays.sort(scores);

        System.out.println(Arrays.toString(scores));
    }
}
