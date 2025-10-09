package com.gideon.calorie_tracker.navigation

import androidx.navigation.NavController
import com.gideon.core.util.UiEvent

fun NavController.navigate(event: UiEvent.Navigate){
    this.navigate(event.route)
}