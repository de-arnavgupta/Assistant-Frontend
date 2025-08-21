package com.arnavgpt.tbd_assistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arnavgpt.tbd_assistant.data.model.BirthdayItem
import com.arnavgpt.tbd_assistant.data.repository.AssistantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val loading: Boolean = true,
    val today: List<BirthdayItem> = emptyList(),
    val upcoming: List<BirthdayItem> = emptyList(),
    val error: String? = null
)

class HomeViewModel(
    private val repo: AssistantRepository = AssistantRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(HomeUiState())
    val ui: StateFlow<HomeUiState> = _ui

    fun load(userId: String, upcomingDays: Int = 14) {
        _ui.value = _ui.value.copy(loading = true, error = null)
        viewModelScope.launch {
            try {
                val today = repo.getToday(userId).birthdays
                val up = repo.getUpcoming(userId, upcomingDays).birthdays
                _ui.value = HomeUiState(loading = false, today = today, upcoming = up)
            } catch (e: Exception) {
                _ui.value = HomeUiState(loading = false, error = e.message)
            }
        }
    }
}
