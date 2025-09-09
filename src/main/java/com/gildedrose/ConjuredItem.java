package com.gildedrose;

public final class ConjuredItem implements ItemType {
    @Override
    public void updateQuality(Item item) {
        decreaseQuality(item);
        decreaseQuality(item);
        item.setSellIn(item.getSellIn() - 1);
        if (item.getSellIn() < 0) {
            decreaseQuality(item);
            decreaseQuality(item);
        }
    }
    private void decreaseQuality(Item item) {
        if (item.getQuality() > 0) {
            item.setQuality(item.getQuality() - 1);
        }
    }
}
