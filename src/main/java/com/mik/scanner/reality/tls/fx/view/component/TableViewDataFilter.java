package com.mik.scanner.reality.tls.fx.view.component;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.TableView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class TableViewDataFilter<T> {

    private final ObservableList<T> dataMaster = FXCollections.observableArrayList();

    private final FilteredList<T> filteredData = new FilteredList<T>(dataMaster, s -> true);

    private final List<Function<T, String>> filterFunctions = new ArrayList<>();

    public void addFilterData(TableView<T> table, List<T> data) {
        dataMaster.setAll(data);
        table.setItems(filteredData);
    }

    public void deleteRow(T item) {
        dataMaster.remove(item);
    }

    @SafeVarargs
    public final void addFunctionFilter(Function<T, String> ...filters) {
        filterFunctions.addAll(Arrays.asList(filters));
    }

    @SafeVarargs
    public final void onTableFilter(String search,
                                    Predicate<T> ...predicates
    ) {
        String filterText = (search == null) ? "" : search.toLowerCase();
        filteredData.setPredicate(dt -> {
            boolean match = filterText.isEmpty() || filterFunctions.stream().map(f-> f.apply(dt))
                    .filter(Objects::nonNull)
                    .map(String::toLowerCase)
                    .anyMatch(value -> value.contains(filterText));
            boolean matchPredicates = Arrays.stream(predicates).allMatch(p -> p.test(dt));
            return match && matchPredicates;
        } );
    }


}
