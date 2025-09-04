package com.example.scheduleapp.data.model

data class Game(
    val Week: String?,
    val Label: String?,
    val TV: String?,
    val Radio: String?,
    val Venue: String?,
    val WLT: String?,
    val GameState: String?,
    val Clock: String?,
    val QuarterShorthand: String?,
    val Quarter: String?,
    val AwayScore: String?,
    val HomeScore: String?,
    val Down: String?,
    val IsHome: Boolean?,
    val ScheduleHeader: String?,
    val IsSuperStadium: Boolean?,
    val CardData: CardData?,
    val Id: Long?,
    val Type: String,
    val Date: Date?,
    val Opponent: Team,
    val Tickets: Tickets?,
    val Result: String?,
    val Home: Boolean,
    val Buttons: List<Button>?,
    val SecondaryButtons: List<Button>?
)

data class Button(
    val Title: String,
    val URL: String
)

data class CardData(
    val ClickthroughURL: String?,
    val IsDefault: String?
)