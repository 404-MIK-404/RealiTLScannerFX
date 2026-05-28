package com.mik.scanner.reality.tls.fx.register;


import com.mik.scanner.reality.tls.fx.model.enums.View;
import javafx.stage.Stage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
@AllArgsConstructor
public class SceneFxRegistry {

    @Getter
    private final Map<View, Stage> stageMap = new EnumMap<>(View.class);


    public void addStage(final Stage stage, final View view) {
        stageMap.put(view, stage);
    }

    public boolean isContainsKey(final View view) {
        return stageMap.containsKey(view);
    }

    public void deleteStageByView(final View view) {
        stageMap.remove(view);
    }



}
