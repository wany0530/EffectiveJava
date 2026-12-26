package chaptor01.item05.contents.factoryMethod;

import java.util.function.Supplier;

/**
 * 팩터리 : 호출할 때마다 특정 타입의 인스턴스를 만들어주는 객체
 *
 * 1. 팩터리 메서드 패턴 : 어떤 객체를 만들지를 하위 클래스(구현체)가 결정한다.
 * 2. Supplier<T> (Java 8) : 팩터리를 표현하는 함수형 인터페이스. 생성자 참조(Tile::new)를 바로 넘길 수 있다.
 * 3. 의존 객체 주입에 응용 : 객체 대신 팩터리를 주입받으면 필요한 시점에, 필요한 만큼 만들 수 있다.
 * 4. 한정적 와일드카드(Supplier<? extends Tile>)를 쓰면 하위 타입의 팩터리도 받을 수 있다.
 */
public class FactoryMethod
{
    // Supplier를 사용한 방식
    static void createMosaic(Supplier<? extends Tile> tileFactory, int count)
    {
        for (int i = 0; i < count; i++)
        {
            System.out.println(tileFactory.get().name());
        }
    }

    public static void main(String[] args)
    {
        // 팩터리 메서드 패턴
        TileFactory factory = new RedTileFactory();
        System.out.println(factory.create().name());

        // Supplier
        createMosaic(RedTile::new, 2);
        createMosaic(BlueTile::new, 1);
    }
}

interface Tile
{
    String name();
}

class RedTile implements Tile
{
    @Override
    public String name()
    {
        return "빨간 타일";
    }
}

class BlueTile implements Tile
{
    @Override
    public String name()
    {
        return "파란 타일";
    }
}

interface TileFactory
{
    Tile create();
}

class RedTileFactory implements TileFactory
{
    @Override
    public Tile create()
    {
        return new RedTile();
    }
}
