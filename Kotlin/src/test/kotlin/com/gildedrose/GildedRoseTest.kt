package com.gildedrose

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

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
        assertEquals(item.quality, 9)
        assertEquals(item.sellIn, 9)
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
        assertEquals(item.sellIn, -3)
        assertEquals(item.quality, 8)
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
        assertEquals(item.sellIn, 9)
        assertEquals(item.quality, 0)
    }
}


