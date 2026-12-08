package ca.gbc.comp3074.kenny_john.comp3074_project

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.material3.*
import androidx.compose.runtime.*


@Composable
fun RestaurantItem(restaurant: Restaurant, onRestaurantDetailsClick: (Int) -> Unit) {
    Row(
        modifier = Modifier.padding(16.dp).fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically
    ){
        Column(
            modifier = Modifier
                .padding(16.dp)
                .padding(16.dp)
        ) {

            Text(
                text = restaurant.name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = restaurant.address,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = restaurant.tags,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            if (restaurant.rating != "") {
                Text(
                    text = restaurant.rating + " stars",
                    fontSize = 16.sp
                )
            }
            Button(
                onClick = {
                    onRestaurantDetailsClick(restaurant.id)
                },
                modifier = Modifier.padding(16.dp)) {
                Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
                Text(text = "Details")

            }
        }
    }
}

@Composable
fun LazyRestaurantList(
    modifier: Modifier,
    restaurants: List<Restaurant>,
    onRestaurantDetailsClick: (Int) -> Unit
) {

    LazyColumn (
        modifier = modifier.padding(16.dp)
            .fillMaxSize()
    ){


        item {
            Text(
                text = "Restaurants",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
        items(restaurants){
                restaurant ->
            RestaurantItem(restaurant, onRestaurantDetailsClick)
            HorizontalDivider()
        }

    }
}




@Composable
fun RestaurantsScreen (
    modifier: Modifier,
    onRestaurantDetailsClick: (Int) -> Unit,
    onCreateRestaurantScreenClick: () -> Unit,
    restaurants: List<Restaurant>
) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredRestaurants by remember(searchQuery, restaurants) {
        derivedStateOf {
            if (searchQuery.isBlank()) {
                restaurants
            } else {
                restaurants.filter {
                    it.name.contains(searchQuery, ignoreCase = true) ||
                            it.address.contains(searchQuery, ignoreCase = true) ||
                            it.tags.contains(searchQuery, ignoreCase = true)
                }
            }
        }
    }

    Column(modifier = modifier.fillMaxWidth()){
        Button(
            onClick = {
                onCreateRestaurantScreenClick()
            },
            modifier = Modifier.padding(16.dp)) {
            Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
            Text(text = "Create Restaurant")

        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            singleLine = true
        )
//        Button(
//            onClick = {
//                onRestaurantsSearchClick()
//            },
//            modifier = Modifier.padding(16.dp)) {
//            Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
//            Text(text = "Search")
//
//        }

        LazyRestaurantList(modifier, filteredRestaurants, onRestaurantDetailsClick)

    }


}