package orlando.leyva.thecheezery_orlandoleyva.utils

import orlando.leyva.thecheezery_orlandoleyva.R

fun getDrawableIdForImage(imageName: String): Int {
    return when (imageName) {
        "americano" -> R.drawable.americano
        "blueberrycake" -> R.drawable.blueberrycake
        "capuccino" -> R.drawable.capuccino
        "caramel_frap" -> R.drawable.caramel_frap
        "chailatte" -> R.drawable.chailatte
        "chickencrepes" -> R.drawable.chickencrepes
        "chocolate_frap" -> R.drawable.chocolate_frap
        "chocolatecupcake" -> R.drawable.chocolatecupcake
        "clubsandwich" -> R.drawable.clubsandwich
        "cold_drinks" -> R.drawable.cold_drinks
        "coldbrew" -> R.drawable.coldbrew
        "espresso" -> R.drawable.espresso
        "hampanini" -> R.drawable.hampanini
        "hot_drinks" -> R.drawable.hot_drinks
        "hotchocolate" -> R.drawable.hotchocolate
        "latte" -> R.drawable.latte
        "lemontartalette" -> R.drawable.lemontartalette
        "matcha" -> R.drawable.matcha
        "muffin" -> R.drawable.muffin
        "nachos" -> R.drawable.nachos
        "oreomilkshake" -> R.drawable.oreomilkshake
        "peanutmilkshake" -> R.drawable.peanutmilkshake
        "phillycheesesteak" -> R.drawable.phillycheesesteak
        "redvelvetcake" -> R.drawable.redvelvetcake
        "salties" -> R.drawable.salties
        "strawberrycheesecake" -> R.drawable.strawberrycheesecake
        "sweets" -> R.drawable.sweets
        "tiramisu" -> R.drawable.tiramisu
        else -> R.drawable.ic_launcher_background
    }
}
