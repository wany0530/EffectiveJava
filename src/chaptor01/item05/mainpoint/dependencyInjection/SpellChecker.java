package chaptor01.item05.mainpoint.dependencyInjection;

import java.util.Arrays;
import java.util.List;

/**
 * 아이템5. 자원을 직접 명시하지 말고 의존 객체 주입을 사용하라.
 *
 * TODO 사전을 직접 만들지 말고 생성자로 주입받기
 * TODO 테스트용 사전을 만들어 넣어보기 (Lexicon을 인터페이스로)
 * TODO Supplier<? extends Lexicon> 팩터리를 넘겨받는 방식으로 바꿔보기
 */
public class SpellChecker
{
    // 사전이 고정되어 있어 다른 사전으로 바꾸거나 테스트하기 어렵다.
    private final Lexicon dictionary = new Lexicon();

    public boolean isValid(String word)
    {
        return dictionary.contains(word);
    }

    public static void main(String[] args)
    {
        SpellChecker spellChecker = new SpellChecker();
        System.out.println(spellChecker.isValid("java"));
        System.out.println(spellChecker.isValid("jvaa"));
    }
}

class Lexicon
{
    private final List<String> words = Arrays.asList("effective", "java");

    public boolean contains(String word)
    {
        return words.contains(word);
    }
}
