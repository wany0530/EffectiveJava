package chaptor02.item10.contents.inheritanceAndEquals;

import java.util.Objects;

/**
 * 상속과 equals
 *
 * 1. 구체 클래스를 확장해 값 필드를 추가하면서 equals 규약을 만족시킬 방법은 없다.
 * 2. "색상이 없는 점과 비교할 때는 색상을 무시"하면 대칭성은 지켜지지만 추이성이 깨진다.
 * 3. instanceof 대신 getClass()로 비교하면 리스코프 치환 원칙이 깨진다.
 * 4. 해결 : 상속 대신 컴포지션을 사용한다. 필드로 Point를 두고 asPoint() 뷰를 제공한다.
 */
public class InheritanceAndEquals
{
    public static void main(String[] args)
    {
        // 상속 : 추이성 위반
        Point red = new ColorPoint(1, 2, "red");
        Point plain = new Point(1, 2);
        Point blue = new ColorPoint(1, 2, "blue");

        System.out.println("red == plain : " + red.equals(plain)); // true
        System.out.println("plain == blue : " + plain.equals(blue)); // true
        System.out.println("red == blue : " + red.equals(blue)); // false

        // 컴포지션
        ColoredPoint a = new ColoredPoint(1, 2, "red");
        ColoredPoint b = new ColoredPoint(1, 2, "blue");
        System.out.println("a == b : " + a.equals(b)); // false
        System.out.println("a.asPoint() == b.asPoint() : " + a.asPoint().equals(b.asPoint())); // true
    }
}

class Point
{
    private final int x;
    private final int y;

    Point(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o)
    {
        if (!(o instanceof Point))
        {
            return false;
        }
        Point p = (Point) o;
        return p.x == x && p.y == y;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(x, y);
    }
}

// 잘못된 예
class ColorPoint extends Point
{
    private final String color;

    ColorPoint(int x, int y, String color)
    {
        super(x, y);
        this.color = color;
    }

    @Override
    public boolean equals(Object o)
    {
        if (!(o instanceof Point))
        {
            return false;
        }
        if (!(o instanceof ColorPoint))
        {
            return o.equals(this);
        }
        return super.equals(o) && ((ColorPoint) o).color.equals(color);
    }

    @Override
    public int hashCode()
    {
        return super.hashCode(); // 색상 없는 점과도 같을 수 있으므로 좌표만 사용한다.
    }
}

// 컴포지션을 사용한 예
class ColoredPoint
{
    private final Point point;
    private final String color;

    ColoredPoint(int x, int y, String color)
    {
        this.point = new Point(x, y);
        this.color = Objects.requireNonNull(color);
    }

    Point asPoint()
    {
        return point;
    }

    @Override
    public boolean equals(Object o)
    {
        if (!(o instanceof ColoredPoint))
        {
            return false;
        }
        ColoredPoint cp = (ColoredPoint) o;
        return cp.point.equals(point) && cp.color.equals(color);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(point, color);
    }
}
