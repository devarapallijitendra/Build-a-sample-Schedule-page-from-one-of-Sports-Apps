package com.example.scheduleapp.data.model

data class ScheduleResponse(
    val Team: Team,
    val DefaultGameId: Long,
    val GameSection: List<GameSection>
)