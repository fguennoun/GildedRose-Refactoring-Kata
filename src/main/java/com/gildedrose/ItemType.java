package com.gildedrose;

public sealed interface ItemType permits StandardItem, AgedBrie, Sulfuras, BackstagePass, ConjuredItem {
    void updateQuality(Item item);
}
