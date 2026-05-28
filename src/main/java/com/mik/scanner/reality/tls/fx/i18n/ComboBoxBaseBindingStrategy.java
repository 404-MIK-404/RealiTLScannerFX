package com.mik.scanner.reality.tls.fx.i18n;


import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.binding.StringBinding;
import javafx.scene.Node;
import javafx.scene.control.ComboBoxBase;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ComboBoxBaseBindingStrategy implements BindingStrategyI18n {


    @Override
    public void bind(Node node, SpringFxLocalizationLoader localizationLoader, String key) {
        ComboBoxBase<?> comboBoxBase = (ComboBoxBase<?>) node;
        StringBinding binding = createStringBinding(localizationLoader, key);
        comboBoxBase.promptTextProperty().bind(binding);
    }

    @Override
    public Class<?> type() {
        return ComboBoxBase.class;
    }


}
