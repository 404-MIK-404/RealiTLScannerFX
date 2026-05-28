package com.mik.scanner.reality.tls.fx.i18n;


import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.binding.StringBinding;
import javafx.scene.Node;
import javafx.scene.control.Labeled;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LabeledBindingStrategy implements BindingStrategyI18n {


    @Override
    public void bind(Node node, SpringFxLocalizationLoader localizationLoader, String key) {
        Labeled label = (Labeled) node;
        label.textProperty().bind(createStringBinding(localizationLoader, key));
        /*
        StringBinding binding = createStringBinding(localizationLoader, key);
        label.textProperty().bind(binding);

         */
    }

    @Override
    public Class<?> type() {
        return Labeled.class;
    }


}
