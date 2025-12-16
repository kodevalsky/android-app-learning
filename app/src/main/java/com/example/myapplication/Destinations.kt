package com.example.myapplication

interface Routable {
    val route: String
}

object OverviewScreen : Routable {
    override val route: String = "main/overview"
}

object Account: Routable {
    override val route: String = "main/account"
}

object Sensor: Routable {
    override val route: String = "main/sensor"
}

object Intents: Routable {
    override val route: String = "main/intent"
}
