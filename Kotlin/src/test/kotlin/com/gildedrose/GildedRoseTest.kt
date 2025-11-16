package com.gildedrose

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

internal class GildedRoseTest {

    @Test
    fun `legendary items always stay the same`() {
        val item = Item(
            name = "Sulfuras, Hand of Ragnaros",
            sellIn = 10,
            quality = 80
        )
        val app = GildedRose(listOf(item))

        app.updateQuality()

        assertEquals(item, app.items[0])
    }

    @Test
    fun `normal items lower in quality and sell in by 1 every day`() {
        val itemBefore = Item(
            name = "some item",
            sellIn = 10,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(9, item.quality)
        assertEquals(9, item.sellIn)
    }

    @Test
    fun `quality decreases by 2 for normal items when the sell by date has passed`() {
        val itemBefore = Item(
            name = "some item",
            sellIn = -2,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(-3, item.sellIn)
        assertEquals(8, item.quality)
    }

    @Test
    fun `quality doesn't go below 0`() {
        val itemBefore = Item(
            name = "some item",
            sellIn = 10,
            quality = 0
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(9, item.sellIn)
        assertEquals(0, item.quality)
    }

    @Test
    fun `aged brie increases with quality over time`() {
        val itemBefore = Item(
            name = "Aged Brie",
            sellIn = 10,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(9, item.sellIn)
        assertEquals(11, item.quality)
    }

    @Test
    fun `aged brie increases with quality at a faster rate past it's sell by date`() {
        val itemBefore = Item(
            name = "Aged Brie",
            sellIn = -2,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(-3, item.sellIn)
        assertEquals(12, item.quality)
    }

    @Test
    fun `quality never surpasses 50 for non legendary items`() {
        val itemBefore = Item(
            name = "Aged Brie",
            sellIn = 10,
            quality = 50
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(9, item.sellIn)
        assertEquals(50, item.quality)
    }

    @Test
    fun `backstage passes increase in quality by 1 when the concert is far away`() {
        val itemBefore = Item(
            name = "Backstage passes to a TAFKAL80ETC concert",
            sellIn = 15,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(14, item.sellIn)
        assertEquals(11, item.quality)
    }

    @ParameterizedTest
    @ValueSource(ints = [6, 7, 8, 9, 10])
    fun `backstage passes increase in quality by 2 when the concert is quite close`(daysUntilConcert: Int) {
        val itemBefore = Item(
            name = "Backstage passes to a TAFKAL80ETC concert",
            sellIn = daysUntilConcert,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(daysUntilConcert - 1, item.sellIn)
        assertEquals(12, item.quality)
    }

    @ParameterizedTest
    @ValueSource(ints = [1, 2, 3, 4, 5])
    fun `backstage passes increase in quality by 3 when the concert is imminent`(daysUntilConcert: Int) {
        val itemBefore = Item(
            name = "Backstage passes to a TAFKAL80ETC concert",
            sellIn = daysUntilConcert,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(daysUntilConcert - 1, item.sellIn)
        assertEquals(13, item.quality)
    }

    @Test
    fun `backstage passes are worthless after the concert`() {
        val itemBefore = Item(
            name = "Backstage passes to a TAFKAL80ETC concert",
            sellIn = 0,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(-1, item.sellIn)
        assertEquals(0, item.quality)
    }

    @Test
    fun `conjured items degrade in quality at twice the rate`() {
        val itemBefore = Item(
            name = "Conjured Item",
            sellIn = 10,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(9, item.sellIn)
        assertEquals(8, item.quality)
    }

    @Test
    fun `conjured items degrade in quality at quadruple the rate after sell by date`() {
        val itemBefore = Item(
            name = "Conjured Item",
            sellIn = -10,
            quality = 10
        )
        val app = GildedRose(listOf(itemBefore))

        app.updateQuality()

        val item = app.items[0]
        assertEquals(-11, item.sellIn)
        assertEquals(6, item.quality)
    }
}


