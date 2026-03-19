package com.example.fourthlab.data

import com.example.fourthlab.R

object PlaceRepository {
    private val places = listOf(
        // Attractions (5 places)
        Place(
            id = 1,
            titleResId = R.string.place_dam_title,
            shortDescResId = R.string.place_dam_desc_short,
            fullDescResId = R.string.place_dam_desc_full,
            addressResId = R.string.place_dam_address,
            hoursResId = R.string.place_dam_hours,
            imageResId = R.drawable.dam,
            category = Category.ATTRACTIONS
        ),
        Place(
            id = 2,
            titleResId = R.string.place_sevastyanov_title,
            shortDescResId = R.string.place_sevastyanov_desc_short,
            fullDescResId = R.string.place_sevastyanov_desc_full,
            addressResId = R.string.place_sevastyanov_address,
            hoursResId = R.string.place_sevastyanov_hours,
            imageResId = R.drawable.sevastyanov_house,
            category = Category.ATTRACTIONS
        ),
        Place(
            id = 3,
            titleResId = R.string.place_drama_theatre_title,
            shortDescResId = R.string.place_drama_theatre_desc_short,
            fullDescResId = R.string.place_drama_theatre_desc_full,
            addressResId = R.string.place_drama_theatre_address,
            hoursResId = R.string.place_drama_theatre_hours,
            imageResId = R.drawable.drama_theatre,
            category = Category.ATTRACTIONS
        ),
        Place(
            id = 4,
            titleResId = R.string.place_historical_square_title,
            shortDescResId = R.string.place_historical_square_desc_short,
            fullDescResId = R.string.place_historical_square_desc_full,
            addressResId = R.string.place_historical_square_address,
            hoursResId = R.string.place_historical_square_hours,
            imageResId = R.drawable.historical_square,
            category = Category.ATTRACTIONS
        ),
        Place(
            id = 5,
            titleResId = R.string.place_boris_yeltsin_title,
            shortDescResId = R.string.place_boris_yeltsin_desc_short,
            fullDescResId = R.string.place_boris_yeltsin_desc_full,
            addressResId = R.string.place_boris_yeltsin_address,
            hoursResId = R.string.place_boris_yeltsin_hours,
            imageResId = R.drawable.boris_yeltsin_center,
            category = Category.ATTRACTIONS
        ),

        // Parks (5 places)
        Place(
            id = 6,
            titleResId = R.string.place_mayakovsky_title,
            shortDescResId = R.string.place_mayakovsky_desc_short,
            fullDescResId = R.string.place_mayakovsky_desc_full,
            addressResId = R.string.place_mayakovsky_address,
            hoursResId = R.string.place_mayakovsky_hours,
            imageResId = R.drawable.mayakovsky_park,
            category = Category.PARKS
        ),
        Place(
            id = 7,
            titleResId = R.string.place_kalinovsky_title,
            shortDescResId = R.string.place_kalinovsky_desc_short,
            fullDescResId = R.string.place_kalinovsky_desc_full,
            addressResId = R.string.place_kalinovsky_address,
            hoursResId = R.string.place_kalinovsky_hours,
            imageResId = R.drawable.kalinovsky_park,
            category = Category.PARKS
        ),
        Place(
            id = 8,
            titleResId = R.string.place_waterfall_title,
            shortDescResId = R.string.place_waterfall_desc_short,
            fullDescResId = R.string.place_waterfall_desc_full,
            addressResId = R.string.place_waterfall_address,
            hoursResId = R.string.place_waterfall_hours,
            imageResId = R.drawable.waterfall_park,
            category = Category.PARKS
        ),
        Place(
            id = 9,
            titleResId = R.string.place_shartash_title,
            shortDescResId = R.string.place_shartash_desc_short,
            fullDescResId = R.string.place_shartash_desc_full,
            addressResId = R.string.place_shartash_address,
            hoursResId = R.string.place_shartash_hours,
            imageResId = R.drawable.shartash_lake,
            category = Category.PARKS
        ),
        Place(
            id = 10,
            titleResId = R.string.place_forest_park_title,
            shortDescResId = R.string.place_forest_park_desc_short,
            fullDescResId = R.string.place_forest_park_desc_full,
            addressResId = R.string.place_forest_park_address,
            hoursResId = R.string.place_forest_park_hours,
            imageResId = R.drawable.forest_park,
            category = Category.PARKS
        ),

        // Cafes (5 places)
        Place(
            id = 11,
            titleResId = R.string.place_knigvo_title,
            shortDescResId = R.string.place_knigvo_desc_short,
            fullDescResId = R.string.place_knigvo_desc_full,
            addressResId = R.string.place_knigvo_address,
            hoursResId = R.string.place_knigvo_hours,
            imageResId = R.drawable.knigvo,
            category = Category.CAFES
        ),
        Place(
            id = 12,
            titleResId = R.string.place_sherwood_title,
            shortDescResId = R.string.place_sherwood_desc_short,
            fullDescResId = R.string.place_sherwood_desc_full,
            addressResId = R.string.place_sherwood_address,
            hoursResId = R.string.place_sherwood_hours,
            imageResId = R.drawable.sherwood,
            category = Category.CAFES
        ),
        Place(
            id = 13,
            titleResId = R.string.place_pyl_pl_title,
            shortDescResId = R.string.place_pyl_pl_desc_short,
            fullDescResId = R.string.place_pyl_pl_desc_full,
            addressResId = R.string.place_pyl_pl_address,
            hoursResId = R.string.place_pyl_pl_hours,
            imageResId = R.drawable.pyl_pl,
            category = Category.CAFES
        ),
        Place(
            id = 14,
            titleResId = R.string.place_biblioteka_title,
            shortDescResId = R.string.place_biblioteka_desc_short,
            fullDescResId = R.string.place_biblioteka_desc_full,
            addressResId = R.string.place_biblioteka_address,
            hoursResId = R.string.place_biblioteka_hours,
            imageResId = R.drawable.biblioteka,
            category = Category.CAFES
        ),
        Place(
            id = 15,
            titleResId = R.string.place_kofein_title,
            shortDescResId = R.string.place_kofein_desc_short,
            fullDescResId = R.string.place_kofein_desc_full,
            addressResId = R.string.place_kofein_address,
            hoursResId = R.string.place_kofein_hours,
            imageResId = R.drawable.kofein,
            category = Category.CAFES
        )
    )

    fun getPlaces(): List<Place> = places

    fun getPlacesByCategory(category: Category): List<Place> {
        return places.filter { it.category == category }
    }

    fun getPlaceById(id: Int): Place? {
        return places.find { it.id == id }
    }
}