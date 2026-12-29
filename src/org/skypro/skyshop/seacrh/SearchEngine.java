package org.skypro.skyshop.search;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.stream.Collectors;

public class SearchEngine {

    private final Set<Searchable> searchableItems = new HashSet<>();

    public void add(Searchable item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "Элемент не может быть null"
            );
        }

        searchableItems.add(item);
    }

    public Set<Searchable> search(String searchTerm) {

        Comparator<Searchable> comparator = (first, second) -> {
            int lengthComparison = Integer.compare(
                    second.getName().length(),
                    first.getName().length()
            );

            if (lengthComparison != 0) {
                return lengthComparison;
            }

            return first.getName().compareTo(second.getName());
        };

        if (searchTerm == null || searchTerm.isBlank()) {
            return new TreeSet<>(comparator);
        }

        return searchableItems.stream()
                .filter(item -> item.getSearchTerm()
                        .toLowerCase()
                        .contains(searchTerm.toLowerCase()))
                .collect(Collectors.toCollection(
                        () -> new TreeSet<>(comparator)
                ));
    }

    public Searchable searchMostSuitable(String searchTerm)
            throws BestResultNotFound {

        Searchable bestResult = null;
        int maxMatches = 0;

        if (searchTerm == null || searchTerm.isBlank()) {
            throw new BestResultNotFound("Поисковый запрос пуст");
        }

        for (Searchable item : searchableItems) {

            String text = item.getSearchTerm().toLowerCase();
            String query = searchTerm.toLowerCase();

            int matches = 0;
            int index = 0;

            while ((index = text.indexOf(query, index)) != -1) {
                matches++;
                index += query.length();
            }

            if (matches > maxMatches) {
                maxMatches = matches;
                bestResult = item;
            }
        }

        if (bestResult == null) {
            throw new BestResultNotFound(
                    "Подходящий результат не найден"
            );
        }

        return bestResult;
    }
}
