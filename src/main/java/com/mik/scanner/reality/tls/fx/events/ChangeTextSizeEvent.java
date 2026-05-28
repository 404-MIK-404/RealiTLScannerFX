package com.mik.scanner.reality.tls.fx.events;


import com.mik.scanner.reality.tls.fx.model.enums.View;
import javafx.stage.Stage;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.Map;

@Getter
public class ChangeTextSizeEvent extends ApplicationEvent {

    private Integer textSize;

    public ChangeTextSizeEvent(Object source, Integer textSize) {
        super(source);
        this.textSize = textSize;
    }
}
