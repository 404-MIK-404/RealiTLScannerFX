package com.mik.scanner.reality.tls.fx.i18n;

import com.mik.scanner.reality.tls.fx.loader.SpringFxLocalizationLoader;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.scene.Node;

public interface BindingStrategyI18n {

    void bind(Node node, SpringFxLocalizationLoader localizationLoader, String key);

    Class<?> type();

    default StringBinding createStringBinding(SpringFxLocalizationLoader localizationLoader, String key) {
        return Bindings.createStringBinding(
                () -> localizationLoader.textByKey(key),
                localizationLoader.getResourceBundleProperty()
        );
    };

}
