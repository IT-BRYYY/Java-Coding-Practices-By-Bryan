package OOP;

abstract class SearchStrategy {
    private String strategyName;

    public SearchStrategy(String strategyName) {
        this.strategyName = strategyName;
    }

    public String getStrategyName() {
        return strategyName;
    }

    public abstract boolean matches(String text, String keyword);

    public void search(String[] records, String keyword) {

        System.out.println("Strategy: " + strategyName);
        System.out.println("Keyword: " + keyword);

        boolean found = false;

        for (String record : records) {

            if (matches(record, keyword)) {
                System.out.println("Found: " + record);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching records found.");
        }
    }
}

interface SearchCountable {
    int countMatches(String[] records, String keyword);
}

class ExactMatchSearch extends SearchStrategy {

    public ExactMatchSearch() {
        super("Exact Match Search");
    }

    @Override
    public boolean matches(String text, String keyword) {
        return text.equalsIgnoreCase(keyword);
    }
}

class KeywordMatchSearch extends SearchStrategy
        implements SearchCountable {

    public KeywordMatchSearch() {
        super("Keyword Match Search");
    }

    @Override
    public boolean matches(String text, String keyword) {
        return text.toLowerCase(java.util.Locale.ROOT)
                .contains(keyword.toLowerCase(java.util.Locale.ROOT));
    }

    @Override
    public int countMatches(String[] records, String keyword) {

        int count = 0;

        for (String record : records) {

            if (matches(record, keyword)) {
                count++;
            }
        }

        return count;
    }
}

public class TextSearchDemo {
    public static void main(String[] args) {

        String[] records = {
                "Java",
                "Java Programming",
                "Spring Boot",
                "PostgreSQL",
                "Advanced Java",
                "React"
        };

        SearchStrategy[] strategies = {
                new ExactMatchSearch(),
                new KeywordMatchSearch()
        };

        for (SearchStrategy strategy : strategies) {

            strategy.search(records, "Java");

            if (strategy instanceof SearchCountable) {

                SearchCountable countable =
                        (SearchCountable) strategy;

                System.out.println("Total Matches: "
                        + countable.countMatches(records, "Java"));
            }

            System.out.println();
        }
    }
}