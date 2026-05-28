package com.mik.scanner.reality.tls.fx.i18n;


import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.binding.StringBinding;
import javafx.scene.Node;
import javafx.scene.control.TextInputControl;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class TextInputBindingStrategy implements BindingStrategyI18n {


    @Override
    public void bind(Node node, SpringFxLocalizationLoader localizationLoader, String key) {
        TextInputControl textInputControl = (TextInputControl) node;
        textInputControl.promptTextProperty().bind(createStringBinding(localizationLoader, key));
        //StringBinding binding = createStringBinding(localizationLoader,key);
        //textInputControl.promptTextProperty().bind(binding);
    }

    @Override
    public Class<?> type() {
        return TextInputControl.class;
    }
}
