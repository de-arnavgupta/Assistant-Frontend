package com.arnavgpt.tbd_assistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arnavgpt.tbd_assistant.data.model.CreateFriendCommand
import com.arnavgpt.tbd_assistant.data.model.FriendDto
import com.arnavgpt.tbd_assistant.data.model.UpdateFriendCommand
import com.arnavgpt.tbd_assistant.data.repository.AssistantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class FriendsUiState(
    val loading: Boolean = true,
    val friends: List<FriendDto> = emptyList(),
    val error: String? = null
)

class FriendsViewModel(
    private val repo: AssistantRepository = AssistantRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(FriendsUiState())
    val ui: StateFlow<FriendsUiState> = _ui

    fun load(userId: String) {
        _ui.value = _ui.value.copy(loading = true, error = null)
        viewModelScope.launch {
            try {
                val list = repo.getFriends(userId)
                _ui.value = FriendsUiState(loading = false, friends = list)
            } catch (e: Exception) {
                _ui.value = FriendsUiState(loading = false, error = e.message)
            }
        }
    }

    // Overload #1: matches your current call site (body + userId)
    fun create(body: CreateFriendCommand, userId: String, onDone: () -> Unit) {
        viewModelScope.launch {
            try {
                repo.createFriend(body)
                load(userId)
                onDone()
            } catch (e: Exception) {
                _ui.value = _ui.value.copy(error = e.message)
            }
        }
    }

    // Overload #2: simpler call — userId taken from the body itself
    fun create(body: CreateFriendCommand, onDone: () -> Unit) =
        create(body, body.userId, onDone)

    fun delete(id: String, userId: String) {
        viewModelScope.launch {
            try {
                repo.deleteFriend(id)
                load(userId)
            } catch (e: Exception) {
                _ui.value = _ui.value.copy(error = e.message)
            }
        }
    }

    fun update(id: String, body: UpdateFriendCommand, userId: String, onDone: () -> Unit) {
        viewModelScope.launch {
            try {
                repo.updateFriend(id, body)
                load(userId)
                onDone()
            } catch (e: Exception) {
                _ui.value = _ui.value.copy(error = e.message)
            }
        }
    }
}
