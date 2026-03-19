package com.example.fourthlab.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.fourthlab.R
import com.example.fourthlab.data.PlaceRepository
import com.example.fourthlab.data.Category
import com.example.fourthlab.ui.components.PlaceCard

@Composable
fun CategoryScreen(
    key: String,
    category: Category,
    onPlaceClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {

    val places = PlaceRepository.getPlacesByCategory(category)
    val titleResId = when (category) {
        Category.ATTRACTIONS -> R.string.attractions_title
        Category.PARKS -> R.string.parks_title
        Category.CAFES -> R.string.cafes_title
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(titleResId),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(places.size) { index ->
                PlaceCard(
                    place = places[index],
                    onClick = { onPlaceClick(places[index].id) }
                )
            }
        }
    }
}