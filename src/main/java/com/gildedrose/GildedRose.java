package com.gildedrose;

public class GildedRose {
    private final Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            getItemType(item).updateQuality(item);
        }
    }

    private ItemType getItemType(Item item) {
        if (item.getName().startsWith("Conjured")) {
            return new ConjuredItem();
        }
        return switch (item.getName()) {
            case "Aged Brie" -> new AgedBrie();
            case "Backstage passes to a TAFKAL80ETC concert" -> new BackstagePass();
            case "Sulfuras, Hand of Ragnaros" -> new Sulfuras();
            default -> new StandardItem();
        };
    }
}
