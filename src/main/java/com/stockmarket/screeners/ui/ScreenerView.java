package com.stockmarket.screeners.ui;

import com.stockmarket.base.ui.ViewTitle;
import com.stockmarket.screeners.model.Candle;
import com.stockmarket.screeners.service.screeners.ScreenerService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;
import java.util.List;


@Route("")
@RouteAlias("screeners")
@PageTitle("Screeners")
@Menu(order = 0, title = "Screeners")
class ScreenerView extends VerticalLayout {

    private final ScreenerService screenerService;

    final ComboBox<String> screenerTypes;
    final Button sbmtBtn;
    final Grid<String> stockGrid;

    ScreenerView(ScreenerService screenerService){
        this.screenerService = screenerService;

        screenerTypes = new ComboBox<>("");
        screenerTypes.setPlaceholder("Select Screener");
        screenerTypes.setAllowCustomValue(true);
        screenerTypes.setItems("Doji 1D");
        screenerTypes.setWidth("200px");
        screenerTypes.addCustomValueSetListener(event -> {
            String value = event.getDetail();
            screenerTypes.setValue(value);
        });

        sbmtBtn = new Button("Run", event -> showScreenerStockList());
        sbmtBtn.addThemeVariants(ButtonVariant.PRIMARY);

        var toolbar = new HorizontalLayout();
        toolbar.setWidthFull();
        toolbar.add(new ViewTitle("Screener"));

        stockGrid = new Grid<>();
        stockGrid.addColumn(stock -> stock)
                .setHeader("Stock");
        stockGrid.setEmptyStateText("Run Screener to view stocks");
        stockGrid.setSizeFull();

        var actionRow = new HorizontalLayout();
        actionRow.setWidthFull();
        actionRow.setPadding(true);
        actionRow.setJustifyContentMode(JustifyContentMode.BETWEEN);

        actionRow.add(screenerTypes, sbmtBtn);

        add(toolbar, actionRow, stockGrid);
    }

    private void showScreenerStockList() {
        String selectedScreener = screenerTypes.getValue();

        if (selectedScreener == null || selectedScreener.isBlank()) {
            Notification.show("Please select screener type");
            return;
        }

        List<String> screenerStocks = screenerService.screenerStocks(selectedScreener);

        if(screenerStocks.isEmpty()){
            Notification.show("No stocks met the requirement");
            return;
        }

        stockGrid.setItems(screenerStocks);
    }
}
