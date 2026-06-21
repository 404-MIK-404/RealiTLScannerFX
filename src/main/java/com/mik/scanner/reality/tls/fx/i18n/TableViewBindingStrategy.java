package com.mik.scanner.reality.tls.fx.i18n;


import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.binding.StringBinding;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;

@Component
@AllArgsConstructor
public class TableViewBindingStrategy implements BindingStrategyI18n {


    @Override
    public void bind(Node node, SpringFxLocalizationLoader localizationLoader, String key) {
        TableView<?> table = (TableView<?>) node;
        Deque<TableColumn<?,?>> cursorNodes = new ArrayDeque<>();
        cursorNodes.addAll(table.getColumns());
        while (!cursorNodes.isEmpty()) {
            TableColumn<?,?> column = cursorNodes.pop();
            Object keyColumn = column.getUserData();
            if (keyColumn instanceof String keyStringValue && !keyStringValue.isEmpty()) {
                StringBinding binding = createStringBinding(localizationLoader, key);
                column.textProperty().bind(binding);
            }
            if (!column.getColumns().isEmpty()) cursorNodes.addAll(column.getColumns());
        }
    }

    @Override
    public Class<?> type() {
        return TableView.class;
    }


}
