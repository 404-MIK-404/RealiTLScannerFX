package com.mik.scanner.reality.tls.fx.i18n;


import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.binding.StringBinding;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;

@Component
@AllArgsConstructor
public class MenuBarBindingStrategy implements BindingStrategyI18n {


    @Override
    public void bind(Node node, SpringFxLocalizationLoader localizationLoader, String key) {
        MenuBar menuBar = (MenuBar) node;
        Deque<MenuItem> cursorNodes = new ArrayDeque<>(menuBar.getMenus());
        while (!cursorNodes.isEmpty()) {
            MenuItem item = cursorNodes.pop();
            Object keyMenu = item.getUserData();
            if (keyMenu instanceof String keyStringValue && !keyStringValue.isEmpty()) {
                StringBinding bindingMenu = createStringBinding(localizationLoader, keyStringValue);
                if (!item.textProperty().isBound()) {
                    item.textProperty().bind(bindingMenu);
                }
            }
            if (item instanceof Menu menu) {
                cursorNodes.addAll(menu.getItems());
            }
        }
    }

    @Override
    public Class<?> type() {
        return MenuBar.class;
    }

}
