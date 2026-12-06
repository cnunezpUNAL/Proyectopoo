package org.example.gui;

import javafx.scene.chart.CategoryAxis;

import java.util.List;

public class SmartCategoryAxis extends CategoryAxis {
    private int maxTicks = 6;

    public void setMaxTicks(int maxTicks) {
        this.maxTicks = Math.max(2, maxTicks);
        requestAxisLayout();
    }

    @Override
    protected List<String> calculateTickValues(double length, Object range) {
        @SuppressWarnings("unchecked")
        List<String> categories = (List<String>) range;
        if (categories == null || categories.size() <= maxTicks) {
            return categories;
        }

        List<String> visibleTicks = new ArrayList<>();
        int step = Math.max(1, categories.size() / maxTicks);

        for (int i = 0; i < categories.size(); i += step) {
            visibleTicks.add(categories.get(i));
        }
        return visibleTicks;
    }
}