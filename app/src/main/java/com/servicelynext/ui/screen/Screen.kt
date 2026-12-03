package com.servicelynext.ui.screen

sealed class Screen {
    object Root : Screen()
    object Dashboard : Screen()
    object Services : Screen()
    object Wakelocks : Screen()
    object Settings : Screen()
}
