package com.mik.scanner.reality.tls.fx.view.component;


import com.mik.scanner.reality.tls.fx.service.I18nService;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import com.mik.scanner.reality.tls.fx.util.AlterUtils;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.Optional;


public class TableViewColumnAction extends TableCell<UserScanFilter, String> {

    public static final SimpleObjectProperty<UserScanFilter> onClickDelete = new SimpleObjectProperty<>();

    private final Button deleteButton = new Button();

    private final I18nService i18nService;

    private final HBox actions = new HBox(5, deleteButton);

    {
        actions.setAlignment(Pos.CENTER);
    }

    public TableViewColumnAction(I18nService i18nService) {
        this.i18nService = i18nService;
        onLoadFontIconDelete();
        onActionDeleteButton();
    }



    @Override
    protected void updateItem(String item, boolean empty) {
        super.updateItem(item, empty);
        if (empty) {
            setGraphic(null);
        } else {
            setGraphic(actions);
        }
    }


    private void onLoadFontIconDelete() {
        FontIcon deleteIcon = new FontIcon("fas-trash");
        deleteIcon.setScaleX(0.7);
        deleteIcon.setScaleY(0.7);
        deleteButton.setGraphic(deleteIcon);
        deleteButton.getStyleClass().add("button-action-delete");
        deleteButton.setPrefSize(28, 28);
        deleteButton.setMinSize(28, 28);
        deleteButton.setMaxSize(28, 28);
    }

    private void onActionDeleteButton() {
        deleteButton.setOnAction(e -> {
            UserScanFilter filter = getTableView().getItems().get(getIndex());
            Optional<ButtonType> result = AlterUtils.buildAlter(Alert.AlertType.WARNING,
                    i18nService.get("alter.exit.header-text"),
                    i18nService.get("alter.exit.header-text"),
                    i18nService.button("alter.exit.button.name.yes", ButtonBar.ButtonData.YES),
                    i18nService.button("alter.exit.button.name.no", ButtonBar.ButtonData.NO)
            );
            result.ifPresent(buttonType -> {
                ButtonBar.ButtonData buttonData = buttonType.getButtonData();
                if (buttonData != ButtonBar.ButtonData.YES) return;
                onClickDelete.set(filter);
            });
        });
    }

}
