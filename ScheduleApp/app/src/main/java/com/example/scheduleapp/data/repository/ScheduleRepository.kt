package com.example.scheduleapp.data.repository

import com.example.scheduleapp.data.remote.ScheduleApi
import javax.inject.Inject

class ScheduleRepository @Inject constructor(
    private val api: ScheduleApi
) {
    suspend fun getSchedule() = api.getSchedule()
}