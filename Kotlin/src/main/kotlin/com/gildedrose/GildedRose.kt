package com.gildedrose


class GildedRose(val items: List<Item>) {

    companion object {
        private const val AGED_BRIE = "Aged Brie"
        private const val BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert"
        private const val SULFURAS = "Sulfuras, Hand of Ragnaros"
    }

    fun updateQuality() {
        for (item in items) {
            if (item.name == SULFURAS) continue

            when (item.name) {
                AGED_BRIE -> {
                    incrementQualityFor(item)
                }

                BACKSTAGE_PASSES -> {
                    incrementQualityFor(item)
                    if (item.sellIn < 11) incrementQualityFor(item)
                    if (item.sellIn < 6) incrementQualityFor(item)
                }

                else -> {
                    if (item.quality > 0) {
                        item.quality = item.quality - 1
                    }
                }
            }

            item.sellIn = item.sellIn - 1

            if (item.sellIn < 0) {
                if (item.name != AGED_BRIE) {
                    if (item.name != BACKSTAGE_PASSES) {
                        if (item.quality > 0) {
                            item.quality = item.quality - 1
                        }
                    } else {
                        item.quality = item.quality - item.quality
                    }
                } else {
                    incrementQualityFor(item)
                }
            }
        }
    }

    private fun incrementQualityFor(item: Item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1
        }
    }

}

