package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GildedRoseTest {
    @Test
    void standardItem_qualityAndSellInDecrease() {
        Item[] items = { new Item("Standard", 10, 20) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(9, items[0].getSellIn());
        assertEquals(19, items[0].getQuality());
    }

    @Test
    void standardItem_qualityNeverNegative() {
        Item[] items = { new Item("Standard", 5, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].getQuality());
    }

    @Test
    void standardItem_qualityDegradesTwiceAfterSellIn() {
        Item[] items = { new Item("Standard", 0, 10) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(8, items[0].getQuality());
    }

    @Test
    void agedBrie_increasesQuality() {
        Item[] items = { new Item("Aged Brie", 2, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(1, items[0].getQuality());
    }

    @Test
    void agedBrie_qualityNeverMoreThan50() {
        Item[] items = { new Item("Aged Brie", 2, 50) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].getQuality());
    }

    @Test
    void agedBrie_qualityIncreasesTwiceAfterSellIn() {
        Item[] items = { new Item("Aged Brie", 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(2, items[0].getQuality());
    }

    @Test
    void sulfuras_neverChanges() {
        Item[] items = { new Item("Sulfuras, Hand of Ragnaros", 0, 80) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].getSellIn());
        assertEquals(80, items[0].getQuality());
    }

    @Test
    void backstagePass_increasesQuality() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(21, items[0].getQuality());
    }

    @Test
    void backstagePass_increasesBy2When10DaysOrLess() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(22, items[0].getQuality());
    }

    @Test
    void backstagePass_increasesBy3When5DaysOrLess() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(23, items[0].getQuality());
    }

    @Test
    void backstagePass_qualityDropsTo0AfterConcert() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].getQuality());
    }

    @Test
    void backstagePass_qualityNeverMoreThan50() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(50, items[0].getQuality());
    }

    @Test
    void conjuredItem_degradesTwiceAsFast() {
        Item[] items = { new Item("Conjured Mana Cake", 3, 6) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(4, items[0].getQuality());
    }

    @Test
    void conjuredItem_degradesTwiceAsFastAfterSellIn() {
        Item[] items = { new Item("Conjured Mana Cake", 0, 6) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(2, items[0].getQuality());
    }

    @Test
    void conjuredItem_qualityNeverNegative() {
        Item[] items = { new Item("Conjured Mana Cake", 0, 1) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(0, items[0].getQuality());
    }

    @Test
    void foo() {
        Item[] items = new Item[] { new Item("foo", 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals("foo", items[0].getName());
    }
}
