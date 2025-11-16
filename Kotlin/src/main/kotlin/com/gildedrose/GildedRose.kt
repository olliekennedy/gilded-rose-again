package com.gildedrose


class GildedRose(val items: List<Item>) {

    companion object {
        private const val AGED_BRIE = "Aged Brie"
        private const val BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert"
        private const val CONJURED_ITEM = "Conjured Item"
        private const val SULFURAS = "Sulfuras, Hand of Ragnaros"
    }

    fun updateQuality() {
        for (item in items) {
            when (item.name) {
                SULFURAS -> continue

                AGED_BRIE -> {
                    incrementQualityFor(item)
                    if (item.sellIn <= 0) incrementQualityFor(item)
                }

                BACKSTAGE_PASSES -> {
                    incrementQualityFor(item)
                    if (item.sellIn < 11) incrementQualityFor(item)
                    if (item.sellIn < 6) incrementQualityFor(item)
                    if (item.sellIn <= 0) item.quality = 0
                }

                CONJURED_ITEM -> {
                    decreaseQualityFor(item)
                    decreaseQualityFor(item)
                    if (item.sellIn <= 0) {
                        decreaseQualityFor(item)
                        decreaseQualityFor(item)
                    }
                }

                else -> {
                    decreaseQualityFor(item)
                    if (item.sellIn <= 0) decreaseQualityFor(item)
                }
            }

            item.sellIn -= 1
        }
    }

    private fun decreaseQualityFor(item: Item) {
        if (item.quality > 0) item.quality -= 1
    }

    private fun incrementQualityFor(item: Item) {
        if (item.quality < 50) item.quality += 1
    }

}

