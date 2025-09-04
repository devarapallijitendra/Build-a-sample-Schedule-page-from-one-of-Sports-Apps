package com.example.scheduleapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.scheduleapp.data.model.ScheduleResponse
import com.example.scheduleapp.data.repository.ScheduleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import android.util.Log

data class ScheduleState(
    val isLoading: Boolean = false,
    val schedule: ScheduleResponse? = null,
    val error: String = ""
)

@HiltViewModel
class ScheduleViewModel @Inject constructor(
    private val repository: ScheduleRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ScheduleState(isLoading = true))
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                Log.d("ScheduleViewModel", "Fetching schedule...")
                val response = repository.getSchedule()
                Log.d("ScheduleViewModel", "Response: ${response.code()} - ${response.message()}")
                if (response.isSuccessful) {
                    _state.value = ScheduleState(schedule = response.body(), isLoading = false)
                } else {
                    _state.value = ScheduleState(error = "Error: ${response.code()} - ${response.message()}", isLoading = false)
                }
            } catch (e: Exception) {
                Log.e("ScheduleViewModel", "Exception: ${e.message}", e)
                _state.value = ScheduleState(error = e.message ?: "Unknown error", isLoading = false)
            }
        }
    }
}