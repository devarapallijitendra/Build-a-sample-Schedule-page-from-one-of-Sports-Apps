package com.example.scheduleapp.data.remote

import com.example.scheduleapp.data.model.ScheduleResponse
import retrofit2.Response
import retrofit2.http.GET

interface ScheduleApi {
    @GET("iOS/interviews/ScheduleExercise/schedule.json")
    suspend fun getSchedule(): Response<ScheduleResponse>
}